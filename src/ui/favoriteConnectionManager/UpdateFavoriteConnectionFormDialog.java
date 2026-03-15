package ui.favoriteConnectionManager;

import appLayer.AppLayer;
import exceptions.stringExceptions.OnlyNumbersStringException;
import exceptions.numberExceptions.PositiveNumberException;
import exceptions.stringExceptions.EmptyStringException;
import favoriteConnection.model.FavoriteConnection;
import ui.interfaces.OnFavoriteConnectionUpdated;
import utils.Icons;

import javax.swing.*;
import java.awt.*;

public class UpdateFavoriteConnectionFormDialog extends JDialog {

    public UpdateFavoriteConnectionFormDialog(FavoriteConnectionItem parent , FavoriteConnection conn, AppLayer app, OnFavoriteConnectionUpdated onUpdate) {
        super((Frame) null, "Editar conexión", true);
        setIconImage(Icons.editIcon.getImage());
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(200, 300));
        setMaximumSize(new Dimension(300, 400));

        // Panel que contiene los campos.
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));

        JTextField nameField = new JTextField(conn.getName());
        nameField.setBorder(BorderFactory.createTitledBorder("Nombre"));

        JTextField hostField = new JTextField(conn.getConfig().getHost());
        hostField.setBorder(BorderFactory.createTitledBorder("Host"));

        JTextField portField = new JTextField(String.valueOf(conn.getConfig().getPort()));
        portField.setBorder(BorderFactory.createTitledBorder("Port"));

        JTextField userField = new JTextField(conn.getConfig().getUser());
        userField.setBorder(BorderFactory.createTitledBorder("Usuario"));

        JTextField passField = new JTextField(conn.getConfig().getPassword());
        passField.setBorder(BorderFactory.createTitledBorder("Contraseña"));

        // Agrega los campos al panel.
        fieldPanel.add(nameField);
        fieldPanel.add(hostField);
        fieldPanel.add(portField);
        fieldPanel.add(userField);
        fieldPanel.add(passField);

        // Panel que contiene los botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        JButton saveBtn = new JButton("Guardar");
        JButton cancelBtn = new JButton("Cancelar");

        // Evento que guarda la conexion y valida que los datos esten correctos, en caso contrario muestra un dialog de error.
        saveBtn.addActionListener(e -> {
            try {
                String host = hostField.getText();
                String user = userField.getText();
                String password = passField.getText();
                String portText = portField.getText().trim();

                if (host.isEmpty() || portText.isEmpty() || user.isEmpty()) {
                    throw new EmptyStringException("Todos los campos deben estar completos.");
                }

                int port;
                try {
                    port = Integer.parseInt(portText);
                } catch (NumberFormatException ex) {
                    throw new OnlyNumbersStringException("El port deber ser un numero.");
                }

                if (port <= 0) throw new PositiveNumberException("El port no puede ser negativo");

                conn.setName(nameField.getText());
                conn.getConfig().setHost(host);
                conn.getConfig().setUser(user);
                conn.getConfig().setPassword(password);
                conn.getConfig().setPort(port);

                app.updateFavorite(conn);
                onUpdate.run();
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al guardar la conexión: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Evento que cierra el dialog.
        cancelBtn.addActionListener(e -> {
            app.updateToRealValue(conn);
            dispose();
        });
        
        
        JButton deleteBtn = new JButton("Eliminar", Icons.trashIcon);
        deleteBtn.setForeground(Color.RED);
        deleteBtn.setMaximumSize(getMaximumSize());

        // Evento que elimina la conexion.
        deleteBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar esta conexión?\nNo se va a poder recuperar.", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                app.deleteFavorite(conn.getId());
                onUpdate.run();
                dispose();
            }
        });

        // Agrega los botones al panel.
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        // Construye el dialog.
        add(deleteBtn, BorderLayout.NORTH);
        add(fieldPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Posiciona y hace visible y da tamaño(en relacion al contenido).
        pack();
        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
