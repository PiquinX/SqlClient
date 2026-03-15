package ui.centralPanel;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

import appLayer.AppLayer;
import connection.model.MySqlConnectionConfig;
import exceptions.connectionExceptions.DataAccessException;
import exceptions.stringExceptions.EmptyStringException;
import ui.interfaces.OnConnectionSaved;

public class DialogSaveFavorite extends JOptionPane{
	/**
	 * Crea un dialogo para guardar la conexion ingresando un nombre y tira exception para que el padre la maneje.
	 * @param config, app, callback, parent
	 * @throws Exception
	 */
	public DialogSaveFavorite(MySqlConnectionConfig config, AppLayer app, OnConnectionSaved callback, ConnectionForm parent) throws Exception {
        String nombre = showInputDialog(parent, "Nombre para la conexión favorita *", "Guardar favorita", JOptionPane.PLAIN_MESSAGE);
        if (nombre != null && !nombre.trim().isEmpty()) {
        	
            try {            	
            	app.saveFavorite(nombre, config);
            }catch(DataAccessException e) {
            	throw new DataAccessException(e.getMessage());
            }
            
            showMessageDialog(parent, "Conexión guardada con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            callback.run();
        } else if (nombre != null) {
        	throw new EmptyStringException("El nombre no puede quedar vacio.");
        }
    }
}
