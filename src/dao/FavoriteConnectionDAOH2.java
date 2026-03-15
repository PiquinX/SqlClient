package dao;

import connection.model.MySqlConnectionConfig;
import connection.template.ConnectionProvider;
import connection.template.DevJdbcTemplate;
import exceptions.connectionExceptions.*;
import favoriteConnection.model.FavoriteConnection;
import connection.interfaces.ResultSetHandler;
import java.sql.*;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FavoriteConnectionDAOH2 implements FavoriteConnectionDAO {
    private final DevJdbcTemplate jdbcTemplate;

    /**
     * Instancia el jdbTemplate y crea la tabla de favoritas en caso de no existir.
     * @param provider
     */
    public FavoriteConnectionDAOH2(ConnectionProvider provider) {
    	
        this.jdbcTemplate = new DevJdbcTemplate(provider);
        initializeSchema();
      
    }

    /**
     * Crea la tabla de favoritas en caso de no existir.
     */
    private void initializeSchema() {
    	
        String sql = """
            CREATE TABLE IF NOT EXISTS favorite_connections (
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL UNIQUE,
                host VARCHAR(255) NOT NULL,
                port INT NOT NULL,
                username VARCHAR(255),
                password VARCHAR(255)
            );
        """;
        try {
            jdbcTemplate.updateTemplate(sql);
        } catch (DataAccessException e) {
            System.err.println("[ERROR] No se pudo inicializar la tabla de conexiones favoritas: " + e.getMessage());
        }
    }

    /**
     * Guarda una conexion si no existe una con el mismo nombre.
     * @param conn
     */
    public void save(FavoriteConnection conn) throws DataAccessException {
    	if (existsByName(conn.getName())) {
            throw new RepeatedConexionException("Ya existe una conexión favorita con ese nombre: " + conn.getName());
        }
    	
        try {    
            String sql = String.format("""
                INSERT INTO favorite_connections (name, host, port, username, password)
                VALUES ('%s', '%s', %d, '%s', '%s')
            """,
                conn.getName(),
                conn.getConfig().getHost(),
                conn.getConfig().getPort(),
                conn.getConfig().getUser(),
                conn.getConfig().getPassword()
            );
            
            jdbcTemplate.updateTemplate(sql);
        } catch (QueryException e) {
            throw new DataAccessException("No se pudo actualizar la conexion:" + e.getMessage());
        }
    }

    /**
     * Devuelve todas las conexiones guardadas en una lista.
     * @return List<FavoriteConnection>
     */
    public List<FavoriteConnection> getAll() {
        String sql = "SELECT * FROM favorite_connections";
        try {
        	
            return jdbcTemplate.queryTemplate(sql, new ResultSetHandler<List<FavoriteConnection>>() {
            	
                public List<FavoriteConnection> handle(ResultSet rs) throws SQLException {
                    List<FavoriteConnection> list = new ArrayList<>();
                    while (rs.next()) {
                        MySqlConnectionConfig config = new MySqlConnectionConfig(
                            rs.getString("host"),
                            rs.getInt("port"),
                            rs.getString("username"),
                            rs.getString("password")
                        );
                        FavoriteConnection conn = new FavoriteConnection(
                            rs.getInt("id"),
                            rs.getString("name"),
                            config
                        );
                        list.add(conn);
                    }
                    return list;
                }
            });
            
        } catch (DataAccessException e) {
            System.err.println("[ERROR] No se pudo obtener la lista de conexiones: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Busca una conexion por id.
     * @param id
     * @return FavoriteConnection.
     */
    public FavoriteConnection findById(int id) {
        String sql = "SELECT * FROM favorite_connections WHERE id = " + id;
        try {
            return jdbcTemplate.queryTemplate(sql, new ResultSetHandler<FavoriteConnection>() {
                
                public FavoriteConnection handle(ResultSet rs) throws SQLException {
                    if (rs.next()) {
                        MySqlConnectionConfig config = new MySqlConnectionConfig(
                            rs.getString("host"),
                            rs.getInt("port"),
                            rs.getString("username"),
                            rs.getString("password")
                        );
                        return new FavoriteConnection(
                            rs.getInt("id"),
                            rs.getString("name"),
                            config
                        );
                    }
                    return null;
                }
            });
            
        } catch (DataAccessException e) {
            System.err.println("[ERROR] No se pudo buscar la conexión con ID " + id + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Actualiza una conexion.
     * @param conn
     */
    public void update(FavoriteConnection conn) throws DataAccessException {
    	if (existsByNameAndId(conn.getName(), conn.getId())) {
            throw new RepeatedConexionException("Ya existe una conexión favorita con ese nombre: " + conn.getName());
        }
    	
    	try {
	        String sql = """
	            UPDATE favorite_connections
	            SET name = '%s',
	                host = '%s',
	                port = %d,
	                username = '%s',
	                password = '%s'
	            WHERE id = %d;
	        """.formatted(
	            conn.getName(),
	            conn.getConfig().getHost(),
	            conn.getConfig().getPort(),
	            conn.getConfig().getUser(),
	            conn.getConfig().getPassword(),
	            conn.getId()
	        );

            jdbcTemplate.updateTemplate(sql);
            System.out.println("[INFO] Conexión actualizada: " + conn.getName());
        } catch (DataAccessException e) {
        	throw new DataAccessException("No se pudo actualizar la conexion:" + e.getMessage());
        }
    }


    /**
     * Elimina una conexion mediante id.
     * @param id
     */
    public void delete(int id) {
        String sql = "DELETE FROM favorite_connections WHERE id = " + id;
        try {
            jdbcTemplate.updateTemplate(sql);
        } catch (DataAccessException e) {
            System.err.println("[ERROR] No se pudo eliminar la conexión con ID " + id + ": " + e.getMessage());
        }
    }
    
    /**
     * Verifica que no exista una conexion con el nombre recibido por parametro.
     * @param name
     * @return boolean
     */
    public boolean existsByName(String name) {
        String sql = "SELECT COUNT(*) AS count FROM favorite_connections WHERE name = '" + name + "'";
        
        try {
        	return jdbcTemplate.queryTemplate(sql, new ResultSetHandler<Boolean>() {
        		public Boolean handle(ResultSet rs) {
        			try {
        				return rs.next() && rs.getInt("count") > 0;
        			}catch(SQLException e) {
        				return false;
        			}
        		}
        	});
            
        } catch (DataAccessException e) {
            System.err.println("[ERROR] No se pudo verificar el nombre de la conexión: " + e.getMessage());
            
            return false;
        }
    }
    
    /**
     * Verifica que no exista una conexion con el nombre e id recibidos por parametro.
     * @param name, id
     * @return boolean
     */
    public boolean existsByNameAndId(String name, int id) {
        String sql = "SELECT COUNT(*) AS count FROM favorite_connections WHERE name = '" + name + "' AND id != '" + id + "'";
        
        try {
        	return jdbcTemplate.queryTemplate(sql, new ResultSetHandler<Boolean>() {
        		public Boolean handle(ResultSet rs) {
        			try {
        				return rs.next() && rs.getInt("count") > 0;
        			}catch(SQLException e) {
        				return false;
        			}
        		}
        	});
            
        } catch (DataAccessException e) {
            System.err.println("[ERROR] No se pudo verificar el nombre de la conexión: " + e.getMessage());
            
            return false;
        }
    }
} 
