package connection.interfaces;

import java.sql.*;

// Esta interfaz es para manejar los resultados de las queries.
public interface ResultSetHandler<T> {
    T handle(ResultSet rs) throws SQLException;
}
