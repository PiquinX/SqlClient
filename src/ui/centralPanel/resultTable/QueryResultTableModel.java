package ui.centralPanel.resultTable;

import javax.swing.table.AbstractTableModel;

import query.QueryResult;

import java.util.List;

public class QueryResultTableModel extends AbstractTableModel {

    private final List<String> columnNames;
    private final List<List<Object>> rows;

    public QueryResultTableModel(QueryResult queryResult) {
        this.columnNames = queryResult.getColumnNames();
        this.rows = queryResult.getRows();
    }

    public int getRowCount() {
        return rows.size();
    }

    public int getColumnCount() {
        return columnNames.size();
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        return rows.get(rowIndex).get(columnIndex);
    }

    public String getColumnName(int column) {
        return columnNames.get(column);
    }

    public Class<?> getColumnClass(int columnIndex) {
        if (!rows.isEmpty() && rows.get(0).get(columnIndex) != null) {
            return rows.get(0).get(columnIndex).getClass();
        }
        return Object.class;
    }
    
    public List<String> getColumnNames() {
        return columnNames;
    }

    public List<List<Object>> getRows() {
        return rows;
    }

}
