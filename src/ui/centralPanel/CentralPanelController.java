package ui.centralPanel;

import ui.interfaces.OnConnectionSaved;
import ui.interfaces.ChangeVisibilityOnConnect;
import ui.interfaces.OnConnect;

import javax.swing.*;

import appLayer.AppLayer;
import connection.model.MySqlConnectionConfig;

import java.awt.*;

public class CentralPanelController extends JPanel {

    private final ConnectionForm connectionForm;
    private final DatabaseAdminPanel adminPanel;
    private OnConnect treeCallback;
    private ChangeVisibilityOnConnect favConnectionCallback;

    /**
     * Crea el panel central con adminPanel y connectionForm. A este ultimo le pasa un OnConnectionSaved callback y el appLayer.
     * @param app, callback
     */
    public CentralPanelController(AppLayer app, OnConnectionSaved savedCallback, OnConnect treeCallback, ChangeVisibilityOnConnect favConnectionCallback) {
    	this.treeCallback = treeCallback;
    	this.favConnectionCallback = favConnectionCallback;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        connectionForm = new ConnectionForm(app, savedCallback, this);
        adminPanel = new DatabaseAdminPanel(app, treeCallback);

        add(connectionForm);
        add(adminPanel);
    }

    /**
     * Cambia el estado de la conexion de adminPanel(obtenido desde connectionForm)
     * y ejecuta los callbacks para mantener coherencia.
     */
    public void onConnectionStateChange(){
    	adminPanel.updateConnectionState(connectionForm.getIsConnected());
    	treeCallback.run();
    	favConnectionCallback.set(!connectionForm.getIsConnected());
    }
    
    // Selecciona un tabla.
    public void selectTable(String newValue) {
    	adminPanel.selectTable(newValue);
    }
    
    // getters y setters
    public void setConnection(MySqlConnectionConfig newConfig) {
    	connectionForm.setConnection(newConfig);
    }
    
    public ConnectionForm getConnectionForm() {
        return connectionForm;
    }

    public DatabaseAdminPanel getAdminPanel() {
        return adminPanel;
    }
}

