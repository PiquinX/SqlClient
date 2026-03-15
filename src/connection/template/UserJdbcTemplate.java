package connection.template;

import java.sql.*;

import exceptions.connectionExceptions.*;
import metadataModel.ColumnMetadata;
import metadataModel.TableMetadata;
import connection.interfaces.*;
import connection.model.ConnectionConfig;

import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class UserJdbcTemplate extends JdbcTemplate {

    public UserJdbcTemplate(ConnectionProvider provider) {
    	super(provider);
    }
    
    protected void prepare() throws DataAccessException{
    	if (conn == null) {
            throw new DataAccessException("No hay una conexión activa.");
        }
    }
    
    protected void finalize() {}
    
    /**
     * Ejecuta USE;
     * @param sql la sentencia SQL a ejecutar
     * @throws DataAccessException si ocurre un error al ejecutar la sentencia
     */
    public void updateCatalog(String sql) throws DataAccessException {
    	prepare();
        try {
        	Statement st = conn.createStatement();
            st.executeUpdate(sql);
            
            String DBName = getDBName(sql);
            conn.setCatalog(DBName);
        } catch (SQLException e) {
            throw new QueryException("Error en update", e);
        }
    }
    
    /**
     * Obtiene las tablas de la DB conectada actual.
     * @return List<TableMetadata> - Lista con las tablas y sus elementos
     * @throws DataAccessException
     */
    public List<TableMetadata> getCurrentDatabaseMetadata() throws DataAccessException {
    	prepare();

    	List<TableMetadata> tables = new ArrayList<>();
        
        try {
            DatabaseMetaData metaData = conn.getMetaData();
            String catalog = conn.getCatalog();
            
            System.out.println("[DEBUG] DB actual: " + catalog);
            if (catalog.length() == 0) {
            	return null;
            }


            ResultSet tablesRs = metaData.getTables(catalog, null, "%", new String[]{"TABLE"});


            while (tablesRs.next()) {
            	System.out.println("[DEBUG] Tabla encontrada: " + tablesRs.getString("TABLE_NAME"));
                String tableName = tablesRs.getString("TABLE_NAME");
                List<ColumnMetadata> columns = new ArrayList<>();

                ResultSet columnsRs = metaData.getColumns(catalog, null, tableName, "%");

                while (columnsRs.next()) {
                    String colName = columnsRs.getString("COLUMN_NAME");
                    String typeName = columnsRs.getString("TYPE_NAME");
                    boolean nullable = columnsRs.getInt("NULLABLE") == DatabaseMetaData.columnNullable;
                    columns.add(new ColumnMetadata(colName, typeName, nullable));
                }

                tables.add(new TableMetadata(tableName, columns));
                columnsRs.close();
            }

            tablesRs.close();
        } catch (SQLException e) {
            throw new DataAccessException("Error al obtener metadatos de la base de datos", e);
        }

        return tables;
    }
    
    /**
     * @param query
     * @return String - Nombre de la base de datos actual.
     * @throws DataAccessException
     */
    private String getDBName(String query) throws DataAccessException {
        query = query.trim().toLowerCase();
        
        
        // Remueve el "use" y el punto y coma al final si está presente:
        // \\s : cualquier carácter de espacio en blanco
        // + : uno o más de estos caracteres seguidos.
        String[] parts = query.split("\\s+");
        if (parts.length >= 2) {
            String dbName = parts[1];
            // Limpia punto y coma u otros caracteres:
            // [...] : busca cualquiera de los caracteres que estén dentro (en este caso ";" y "\\s").
            dbName = dbName.replaceAll("[;\\s]", "");
            return dbName;
        }else {        	
        	throw new DataAccessException("Comando invalido");
        }
        
    }
    
    // Devuelve si esta conectado.
    public boolean isConnected() {
    	return conn != null;
    }

    // getters y setters:
    public void setConfig(ConnectionConfig newConfig) {
    	provider.setConfig(newConfig);
    }
}
