package dao;

import java.util.List;

import exceptions.connectionExceptions.DataAccessException;
import favoriteConnection.model.FavoriteConnection;

public interface FavoriteConnectionDAO {
	public boolean existsByNameAndId(String name, int id);
	public boolean existsByName(String name);
	public void delete(int id);
	public void update(FavoriteConnection conn) throws DataAccessException;
	public FavoriteConnection findById(int id);
	public List<FavoriteConnection> getAll();
	public void save(FavoriteConnection conn) throws DataAccessException;
}
