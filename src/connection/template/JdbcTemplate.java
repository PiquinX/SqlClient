package connection.template;

import java.sql.*;

import exceptions.connectionExceptions.*;
import connection.interfaces.*;

public abstract class JdbcTemplate {

    protected final ConnectionProvider provider;
    protected Connection conn;

    public JdbcTemplate(ConnectionProvider provider) {
        this.provider = provider;
    }
    
    /**
     *  Realiza la conexion.
     */
    public void connect() throws ConnectionException {
    	try {
    		conn = provider.open();
    		if (conn == null) throw new ConnectionException("No se pudo crear la conexion");
    	}catch(Exception e) {
    		throw new ConnectionException("No se pudo crear la conexion");
    	}
    }
    
    /**
     * Cierra la conexion y coloca en null los datos de conexion.
     * @throws Exception
     */
    public void disconnect() throws Exception {
    	provider.close(conn);
    	conn = null;
    }

    // Template method para ejecutar query. 
    // ResultSet handler permite que se realicen multiples manipulaciones de los datos(polimorfismo).
    public <T> T queryTemplate(String sql, ResultSetHandler<T> handler) throws DataAccessException{
    	prepare();
    	return executeQuery(sql, handler);
    }
    
    // Template method para ejecutar update.
    public int updateTemplate(String sql) throws DataAccessException{
    	prepare();
    	return executeUpdate(sql);
    }
    
    /**
     * Realiza una query y devuelve el resultado. Recive un handler para poder manipular el resultSet. Uso: Select
     * @param sql - la sentencia SQL a ejecutar
     * @param handler - el handler que transforma el ResultSet en un valor de tipo T
     * @return el - resultado procesado por el handler
     * @throws DataAccessException - si ocurre un error durante la consulta
     */
    public <T> T executeQuery(String sql, ResultSetHandler<T> handler) throws DataAccessException {
        try {
        	Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            return handler.handle(rs);
        } catch (SQLException e) {
            throw new QueryException("Error al ejecutar query", e);
        }finally {
        	finalize();
        }
    }
    
    /**
     * Ejecuta una única operación de modificación (INSERT, UPDATE o DELETE).
     * @param sql la sentencia SQL a ejecutar
     * @return el número de filas afectadas
     * @throws DataAccessException si ocurre un error al ejecutar la sentencia
     */
    public int executeUpdate(String sql) throws DataAccessException {
        try {
        	Statement st = conn.createStatement();
        	
            return st.executeUpdate(sql);
        } catch (SQLException e) {
            throw new QueryException("Error en update", e);
        }finally {
        	finalize();
        }
    }

    abstract protected void prepare() throws DataAccessException;
    abstract protected void finalize();
}
