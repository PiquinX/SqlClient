package connection.template;

import java.sql.*;

import exceptions.connectionExceptions.*;
import connection.interfaces.*;

public class DevJdbcTemplate extends JdbcTemplate {
	
    public DevJdbcTemplate(ConnectionProvider provider) {
    	super(provider);
    }
    
    protected void prepare() throws DataAccessException {
    	connect();
    }
    protected void finalize() {
    	try {
    		disconnect();
            System.out.println("[DEBUG] Conexión cerrada después de update");
        } catch (Exception e) {
            System.err.println("[ERROR] Fallo al cerrar conexión: " + e.getMessage());
        }
    }
}
