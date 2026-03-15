package dao;

import java.util.List;

import connection.model.MySqlConnectionConfig;
import exceptions.connectionExceptions.ConnectionException;
import exceptions.connectionExceptions.DataAccessException;
import metadataModel.TableMetadata;
import query.QueryResult;

public interface UserConnectionDao {
	public void connect(MySqlConnectionConfig newConfig) throws ConnectionException;
	public void disconnect();
	public int update(String sql) throws DataAccessException;
	public void updateCatalog(String sql);
	public QueryResult query(String sql) throws DataAccessException;
	public boolean isConnected();
	public List<TableMetadata> getDBMetadata() throws DataAccessException;
}
