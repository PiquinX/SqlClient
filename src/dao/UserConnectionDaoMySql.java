package dao;

import java.util.List;

import connection.model.MySqlConnectionConfig;
import connection.template.ConnectionProvider;
import connection.template.DevJdbcTemplate;
import connection.template.UserJdbcTemplate;
import exceptions.connectionExceptions.*;
import metadataModel.TableMetadata;
import query.QueryResult;
import query.UserQueryResultSetHandler;

public class UserConnectionDaoMySql implements UserConnectionDao {

    private final UserJdbcTemplate jdbcTemplate;

    public UserConnectionDaoMySql(ConnectionProvider provider) {
    	this.jdbcTemplate = new UserJdbcTemplate(provider);
    }
    
    /**
     * Realiza la conexion del usuario.
     */
    public void connect(MySqlConnectionConfig newConfig) throws ConnectionException {
        try {
        	jdbcTemplate.setConfig(newConfig);
            jdbcTemplate.connect();
        } catch (ConnectionException e) {
            throw new ConnectionException(e.getMessage(), e);
        }
    }

    /**
     * Cierra la conexion del usuario.
     */
    public void disconnect() {
        try {
            jdbcTemplate.disconnect();
        } catch (Exception e) {
            System.err.println("[ERROR] No se pudo cerrar la conexión: " + e.getMessage());
        }finally {
        	jdbcTemplate.setConfig(null);
        }
    }

    // Ejecuta una sentencia que actualiza la base de datos.
    public int update(String sql) throws DataAccessException {
        try {
            return jdbcTemplate.updateTemplate(sql);
        } catch (DataAccessException e) {
            throw new DataAccessException("Error al ejecutar UPDATE: " + e.getMessage(), e);
        }
    }
    
    // Actualiza la DB a la que se esta conectado.
    public void updateCatalog(String sql) {
        try {
            jdbcTemplate.updateCatalog(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("Error al ejecutar UPDATE: " + e.getMessage(), e);
        }
    }

    // Ejecuta una query y devluelve un QueryResult.
    public QueryResult query(String sql) {
        try {
            return jdbcTemplate.queryTemplate(sql, new UserQueryResultSetHandler());
        } catch (DataAccessException e) {
            throw new RuntimeException("Error al ejecutar QUERY: " + e.getMessage(), e);
        }
    }
    
    // Devuelve la metadata(Tablas con sus campos) de la base de datos conectada.
    public List<TableMetadata> getDBMetadata() throws DataAccessException {
    	try {    		
    		return jdbcTemplate.getCurrentDatabaseMetadata();
    	}catch(DataAccessException ex) {
    		throw new DataAccessException(ex.getMessage());
    	}
    }
    
    // Devuelve si hay una conexion activa o no.
    public boolean isConnected() {
    	return jdbcTemplate.isConnected();
    }
}

