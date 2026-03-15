package connection.template;

import java.sql.*;

import connection.model.ConnectionConfig;
import exceptions.connectionExceptions.*;

public class ConnectionProvider {
	private ConnectionConfig config;

    public ConnectionProvider(ConnectionConfig config) {
        this.config = config;
    }

    /**
     * Crea una conexion utilizando url, user y password
     * @return Connection
     * @throws ConnectionException
     */
    public Connection open() {
        try {
            String jdbcUrl = config.getJdbcUrl();
            return DriverManager.getConnection(jdbcUrl, config.getUser(), config.getPassword());
        } catch (SQLException e) {
        	System.out.println("[DEBUG] ConnectionProvider: " + e.getMessage());
            throw new RuntimeException("No se pudo abrir la conexión", e);
        }
    }


    /**
     * Cierra la conexion con la.
     * @param conn
     * @throws ConnectionException
     */
    public void close(Connection connection) throws ConnectionException {
        if (connection != null) {
            try {
            	connection.close();
            } catch (SQLException e) {
                throw new ConnectionException("No se pudo cerrar conexión", e);
            }
        }
    }
    
    // Getters y setters:
    public void setConfig (ConnectionConfig newConfig) {
    	config = newConfig;
    }
}
