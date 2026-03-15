package appLayer;

import java.util.*;

import connection.model.H2ConnectionConfig;
import connection.model.MySqlConnectionConfig;
import connection.template.ConnectionProvider;
import dao.FavoriteConnectionDAO;
import dao.FavoriteConnectionDAOH2;
import dao.UserConnectionDao;
import dao.UserConnectionDaoMySql;
import exceptions.connectionExceptions.ConnectionException;
import exceptions.connectionExceptions.DataAccessException;
import favoriteConnection.model.FavoriteConnection;
import metadataModel.TableMetadata;
import query.QueryResult;

public class AppLayer {
	private final FavoriteConnectionDAO favoriteConnectionDAO;
	private final UserConnectionDao userConnectionDao;

    public AppLayer() {
    	// Se instancia el dao de conexiones favoritas con una instancia de H2ConnectionConfig en donde se van a guardar las conexiones favoritas.  
        this.favoriteConnectionDAO = new FavoriteConnectionDAOH2(new ConnectionProvider(new H2ConnectionConfig("./favoritas", "sa","")));
     // Se instancia el dao de conexiones de usuario con una instancia de MySqlConnectionConfig.
        this.userConnectionDao = new UserConnectionDaoMySql(new ConnectionProvider(new MySqlConnectionConfig("", 0, "", "")));
    }

    /**
     * Crea la conexionFavorita con un id en 0, ya que no se usa(podria ser cualquier valor) y la guarda.
     * @param nombre, host, port, user, password
     */
    public void saveFavorite(String nombre, MySqlConnectionConfig config) throws DataAccessException {
        FavoriteConnection conn = new FavoriteConnection(0, nombre, config);
        try {        	
        	favoriteConnectionDAO.save(conn);
        }catch(DataAccessException e) {
        	throw new DataAccessException(e.getMessage());
        }
    }

    /**
     * Devuelve una lista con las conexionesFavoritas.
     * @return List<FavoriteConnection>
     */
    public List<FavoriteConnection> showAllFavorites() {
        return favoriteConnectionDAO.getAll();
    }

    /**
     * Actualiza una conexion.
     * @param updatedConnection
     */
    public void updateFavorite(FavoriteConnection updatedConnection) throws DataAccessException {
    	try {        	
    		favoriteConnectionDAO.update(updatedConnection);
        }catch(DataAccessException e) {
        	throw new DataAccessException(e.getMessage());
        }
    }
    
    /**
     * Pone los valores de la conexion a los que se encuentran en la base de datos. En caso de error o cerrar dialog.
     * @param favoriteConnectionDAO
     */
    public void updateToRealValue(FavoriteConnection conn) {
    	FavoriteConnection originalConnection = favoriteConnectionDAO.findById(conn.getId());
    	
    	conn.setName(originalConnection.getName());
    	conn.setConfig(originalConnection.getConfig());
    }

    /**
     * Elimina una conexion mediante un id.
     * @param id
     */
    public void deleteFavorite(int id) {
    	favoriteConnectionDAO.delete(id);
    }

    /**
     * Busca una conexion mediante un id.
     * @param id
     */
    public FavoriteConnection getFavoriteByID(int id) {
        return favoriteConnectionDAO.findById(id);
    }
    
    // Usuario: 
    
    /**
     * Ejecuta una Query
     * @param sql
     * @return QueryResult
     * @throws DataAccessException
     */
    public QueryResult query(String sql) throws DataAccessException {
    	return userConnectionDao.query(sql);
    }
    
    /**
     * Ejecuta una operación de modificación (INSERT, UPDATE o DELETE).
     * @param sql - sentencia
     * @return int - filas afectadas
     * @throws DataAccessException
     */
    public int update(String sql) throws DataAccessException {
    	return userConnectionDao.update(sql);
    }
    
    /**
     * Actualiza el catalogo, es decir, la base de datos que se esta utilizando actualmente.
     * @param sql
     */
    public void updateCatalog(String sql) {
    	userConnectionDao.updateCatalog(sql);
    }
    
    /**
     * Inicia la conexion con los datos recibidos por parametro.
     * @param config
     * @throws ConnectionException
     */
    public void connect(MySqlConnectionConfig config) throws ConnectionException {
    	try {    		
    		userConnectionDao.connect(config);
    	}catch(ConnectionException ex) {
    		throw new ConnectionException(ex.getMessage(), ex);
    	}
    }
    
    /**
     * Cierra la conexion.
     */
    public void disconnect() {
    	userConnectionDao.disconnect();
    }
    
    /**
     * Retorna si la conexion esta activa.
     * @return
     */
    public boolean isConnected() {
    	return userConnectionDao.isConnected();
    }
    
    /**
     * Devuelve la lista de tablas de la Base de datos actual.
     * @return List<TableMetadata>
     * @throws DataAccessException
     */
    public List<TableMetadata> getDBMetadata() throws DataAccessException {
    	try {    		
    		return userConnectionDao.getDBMetadata();
    	}catch(DataAccessException ex) {
    		throw new DataAccessException(ex.getMessage());
    	}
    }
}
