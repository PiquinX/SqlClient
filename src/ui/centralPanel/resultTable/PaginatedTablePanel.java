package ui.centralPanel.resultTable;

import query.QueryResult;
import utils.Icons;

import javax.swing.*;
import javax.swing.table.JTableHeader;

import exceptions.numberExceptions.InvalidRangeException;
import exceptions.stringExceptions.OnlyNumbersStringException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class PaginatedTablePanel extends JPanel {

    private JTable table;
    private int rowsPerPage = 20;
    private int currentPage = 0;
    private QueryResult queryResult;

    private JButton prevButton;
    private JButton nextButton;
    private JButton settingsButton;
    private JLabel pageInfo;
    
    private int columnToSort = -1;
    private boolean ascending = true;

    public PaginatedTablePanel() {
        setLayout(new BorderLayout());

        table = new JTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Controles de paginación.
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        prevButton = new JButton("Anterior");
        nextButton = new JButton("Siguiente");
        settingsButton = new JButton(Icons.settingsIcon);
        pageInfo = new JLabel();

        // Agrega listeners a los controles de paginacion.
        prevButton.addActionListener((ActionEvent e) -> {
            if (currentPage > 0) {
                currentPage--;
                updateTableData();
            }
        });
        nextButton.addActionListener((ActionEvent e) -> {
            if (currentPage < getTotalPages() - 1) {
                currentPage++;
                updateTableData();
            }
        });
        settingsButton.addActionListener(e -> new PaginationSettingDialog(this));
        settingsButton.setToolTipText("Configurar filas por página");
        

        controlPanel.add(settingsButton);
        controlPanel.add(prevButton);
        controlPanel.add(pageInfo);
        controlPanel.add(nextButton);
        
        JTableHeader header = table.getTableHeader();
        // Agrega evento al header para ordenar la tabla clickeando header de columna.
        header.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int col = table.columnAtPoint(e.getPoint());
                if (col >= 0 && queryResult != null) {
                    if (columnToSort == col) {
                        ascending = !ascending;
                    } else {
                    	columnToSort = col;
                        ascending = true;
                    }
                    queryResult.sort(columnToSort, ascending);
                    updateTableData();
                }
            }
        });

        add(controlPanel, BorderLayout.SOUTH);

        updateNavigationControls();
    }

    /**
     * Actualiza el query result, vuelve a la primera pagina y ordena por default.
     * @param result
     */
    public void setQueryResult(QueryResult result) {
    	queryResult = result;
        currentPage = 0;
        columnToSort = -1;
        ascending = true;
        updateTableData();
    }

    /**
     * Realiza la paginzacion y asigna el modelo a la tabla.
     */
    private void updateTableData() {
        if (queryResult == null) return;

        int start = currentPage * rowsPerPage;
        int end = Math.min(start + rowsPerPage, queryResult.getRows().size());

        List<String> columnNames = queryResult.getColumnNames();
        List<List<Object>> currentRows = queryResult.getRows().subList(start, end);

        QueryResult currentPageResult = new QueryResult(columnNames, currentRows);
        QueryResultTableModel model = new QueryResultTableModel(currentPageResult);
        table.setModel(model);

        // Actualizar encabezado para que el usuario vea como esta ordenado.
        if (columnToSort != -1) {        	
        	JTableHeader header = table.getTableHeader();
        	String name = columnNames.get(columnToSort);
        	name += ascending ? " ▲" : " ▼";
        	table.getColumnModel().getColumn(columnToSort).setHeaderValue(name);
        	
        	header.repaint();
        }

        pageInfo.setText("Página " + (currentPage + 1) + " de " + getTotalPages());
        updateNavigationControls();
    }

    /**
     * Actualiza el estado de los botones dependiendo de si hay o no un resultado.
     */
    private void updateNavigationControls() {
        boolean hasModel = (queryResult != null);
        int totalPages = getTotalPages();
        prevButton.setEnabled(hasModel && currentPage > 0);
        nextButton.setEnabled(hasModel && currentPage < totalPages - 1);
    }

    /**
     * 
     * @return la cantidad de paginas totales, siempre y cuando haya, sino retorna 1.
     */
    private int getTotalPages() {
        if (queryResult == null || queryResult.getRows().size() == 0) return 1;
        return (int) Math.ceil((double) queryResult.getRows().size() / rowsPerPage);
    }
    
    /**
     * Cambia la cantidad de filas por pagina.
     * @param newValue
     */
    public void setRowsPerPage(int newValue) {
    	rowsPerPage = newValue;
    	currentPage = 0;
        updateTableData();
    }
    
    public int getRowsPerPage() {
    	return rowsPerPage;
    }
    
    /**
     * Ordena el query result.
     */
//    public void sortQueryResult() {
//        queryResult.getRows().sort((row1, row2) -> {
//        	// Obtiene los valores de la columna almacenada.
//            Object o1 = row1.get(columnToSort);
//            Object o2 = row2.get(columnToSort);
//            
//            // Si uno es null lo coloca al fondo(-1, negativo) si es ascendente y al inicio si es descendente(1, positivo).
//            if (o1 == null) return ascending ? -1 : 1;
//            if (o2 == null) return ascending ? 1 : -1;
//
//            // Checkea que los objetos sean instancia de Comparable y los castea explicitamente. 
//            // Sino los combierte en String que implementan el Comparable.
//            Comparable c1 = o1 instanceof Comparable ? (Comparable) o1 : o1.toString();
//            Comparable c2 = o2 instanceof Comparable ? (Comparable) o2 : o2.toString();
//            
//            return ascending ? c1.compareTo(c2) : c2.compareTo(c1);
//        });
//    }
}

