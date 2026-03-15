package query;

import java.sql.*;
import java.util.*;

import connection.interfaces.ResultSetHandler;

// Handler del query result. Construye una queryResult con un ResultSet.
public class UserQueryResultSetHandler implements ResultSetHandler<QueryResult> {

    public QueryResult handle(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        List<String> columnNames = new ArrayList<>();
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnName(i));
        }

        List<List<Object>> rows = new ArrayList<>();

        while (rs.next()) {
            List<Object> row = new ArrayList<>();
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));  // Obtiene el valor de cualquier tipo en forma de Objeto.
            }
            rows.add(row);
        }

        return new QueryResult(columnNames, rows);
    }
}
