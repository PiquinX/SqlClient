package query;

import java.util.*;

public class QueryResult {
    private final List<String> columnNames;
    private final List<List<Object>> rows;

    public QueryResult(List<String> columnNames, List<List<Object>> rows) {
        this.columnNames = columnNames;
        this.rows = rows;
    }
    
    /**
     * Ordena el query result.
     */
    public void sort(int columnToSort, boolean ascending) {
        rows.sort((row1, row2) -> {
        	// Obtiene los valores de la columna almacenada.
            Object o1 = row1.get(columnToSort);
            Object o2 = row2.get(columnToSort);
            
            // Si uno es null lo coloca al fondo(-1, negativo) si es ascendente y al inicio si es descendente(1, positivo).
            if (o1 == null) return ascending ? -1 : 1;
            if (o2 == null) return ascending ? 1 : -1;

            // Checkea que los objetos sean instancia de Comparable y los castea explicitamente. 
            // Sino los combierte en String que implementan el Comparable.
            Comparable c1 = o1 instanceof Comparable ? (Comparable) o1 : o1.toString();
            Comparable c2 = o2 instanceof Comparable ? (Comparable) o2 : o2.toString();
            
            return ascending ? c1.compareTo(c2) : c2.compareTo(c1);
        });
    }
    
    // Getters y setters:
    public List<String> getColumnNames() {
        return columnNames;
    }

    public List<List<Object>> getRows() {
        return rows;
    }
}