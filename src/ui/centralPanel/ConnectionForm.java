package ui.centralPanel;

import exceptions.stringExceptions.*;
import exceptions.connectionExceptions.*;
import exceptions.numberExceptions.*;
import ui.interfaces.OnConnectionSaved;
import ui.interfaces.OnConnect;
import connection.model.MySqlConnectionConfig;

import javax.swing.*;

import appLayer.AppLayer;

import java.awt.*;

public class ConnectionForm extends JPanel {

    private final JTextField hostField = new JTextField("localhost", 15);
    private final JTextField portField = new JTextField("3306", 5);
    private final JTextField userField = new JTextField(10);
    private final JPasswordField passField = new JPasswordField(10);

    private final JButton connectBtn = new JButton("Conectar");
    private final JButton disconnectBtn = new JButton("Desconectar");
    private final JButton saveFavBtn = new JButton("Guardar como favorita");

    private final AppLayer app;
    private final OnConnectionSaved callback;

    private boolean isConnected = false;
    private final CentralPanelController controller;

    public ConnectionForm(AppLayer app, OnConnectionSaved callback, CentralPanelController controller) {
        this.app = app;
        this.callback = callback;
        this.controller = controller;
        setLayout(new BorderLayout());

        JPanel fieldPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        hostField.setBorder(BorderFactory.createTitledBorder("Host *"));
        portField.setBorder(BorderFactory.createTitledBorder("Port *"));
        userField.setBorder(BorderFactory.createTitledBorder("Usuario *"));
        passField.setBorder(BorderFactory.createTitledBorder("Contraseña"));

        fieldPanel.add(hostField);
        fieldPanel.add(portField);
        fieldPanel.add(userField);
        fieldPanel.add(passField);

        JPanel buttonPanel = new JPanel();

        connectBtn.addActionListener(e -> {
        	try {        		
        		app.connect(getConnection());
        		setIsConnected(true);
        	} catch(ConnectionException ex) {
        		JOptionPane.showMessageDialog(this, "No se pudo Conectar con la Base de datos.	", "Error", JOptionPane.ERROR_MESSAGE);
        	}
        });

        disconnectBtn.addActionListener(e -> {
        	app.disconnect();
            setIsConnected(false);
        });
        
        disconnectBtn.setVisible(false);

        // Evento que obtiene los valores de los fields y llama a un dialogo para guardar
        // la ocnexion favorita.
        saveFavBtn.addActionListener(e -> {
            try {
                String host = hostField.getText();
                String portText = portField.getText().trim();
                String user = userField.getText();
                String password = new String(passField.getPassword());
                int port;

                if (host.isEmpty() || portText.isEmpty() || user.isEmpty()) {
                    throw new EmptyStringException("Host, Port y Usuario deben tener contenido.");
                }

                try {
                    port = Integer.parseInt(portText);
                } catch (Exception ex) {
                    throw new OnlyNumbersStringException("El port deber ser un número.");
                }

                if (port <= 0) throw new PositiveNumberException("El port no puede ser negativo");

                new DialogSaveFavorite(new MySqlConnectionConfig(host, port, user, password), app, callback, this);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al guardar la conexión: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        });

        buttonPanel.add(connectBtn);
        buttonPanel.add(disconnectBtn);
        buttonPanel.add(saveFavBtn);

        add(fieldPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // Actualiza le estado de la conexion y ejecuta el callback.
    private void updateConnectionState() {
        connectBtn.setVisible(!isConnected);
        disconnectBtn.setVisible(isConnected);

        hostField.setEditable(!isConnected);
        portField.setEditable(!isConnected);
        userField.setEditable(!isConnected);
        passField.setEditable(!isConnected);
        controller.onConnectionStateChange();
    }

    // Getters y setters:
    public void setIsConnected(boolean value) {
        this.isConnected = value;
        updateConnectionState();
    }

    public boolean getIsConnected() {
        return isConnected;
    }

    public MySqlConnectionConfig getConnection(){
    	String host = hostField.getText();
    	String portText = portField.getText().trim();
    	String user = userField.getText();
    	String password = new String(passField.getPassword());
    	
    	return new MySqlConnectionConfig(host, Integer.parseInt(portText) | 0, user, password);
    }
    
    public void setConnection(MySqlConnectionConfig newConfig) {
    	hostField.setText(newConfig.getHost());
    	portField.setText(Integer.toString(newConfig.getPort()));
    	userField.setText(newConfig.getUser());
    	passField.setText(newConfig.getPassword());
    }
}


