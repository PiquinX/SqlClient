package metadataModel;

import java.util.List;

// Estructura de una tabla DB.
public class TableMetadata {
    public String tableName;
    public List<ColumnMetadata> columns;

    public TableMetadata(String tableName, List<ColumnMetadata> columns) {
        this.tableName = tableName;
        this.columns = columns;
    }
}
