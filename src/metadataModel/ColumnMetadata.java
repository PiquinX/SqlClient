package metadataModel;

// Estructura de la columna de la TableMetadata.
public class ColumnMetadata {
    public String columnName;
    public String typeName;
    public boolean isNullable;

    public ColumnMetadata(String columnName, String typeName, boolean isNullable) {
        this.columnName = columnName;
        this.typeName = typeName;
        this.isNullable = isNullable;
    }
}
