package ui.centralPanel;

import javax.swing.*;

import appLayer.AppLayer;
import query.QueryResult;
import ui.centralPanel.resultTable.PaginatedTablePanel;
import ui.interfaces.OnConnect;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DatabaseAdminPanel extends JPanel {

    private final JTextArea queryArea;
    private final PaginatedTablePanel resultTable;
    private final JButton executeButton;
    private final JButton clearButton;
    private final AppLayer app;
    
    private boolean isConnected = false;

    // Text Area + ResultTable.
    public DatabaseAdminPanel(AppLayer app, OnConnect queryCallback) {
    	this.app = app;
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout(5, 5));

        queryArea = new JTextArea(5, 30);
        queryArea.setBorder(BorderFactory.createTitledBorder("ConsultaSQL:"));
        JScrollPane queryScroll = new JScrollPane(queryArea);
        topPanel.add(queryScroll, BorderLayout.CENTER);
        
        // Tabla que muestra los resultados paginados.
        resultTable = new PaginatedTablePanel();

        JPanel buttonPanel = new JPanel();
        
        executeButton = new JButton("Ejecutar");
        clearButton = new JButton("Limpiar");
        
        // Elimina el contenido del textArea.
        clearButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				queryArea.setText("");
				
			}
		});
        
        // Evento que llama a un metodo especifico de la appLayer dependiendo del la sentencia SQL utilizada.
        executeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sql = queryArea.getText().trim();
                if (sql.isEmpty()) {
                    JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Ingrese una consulta SQL.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String lowerSql = sql.toLowerCase();

                try {
                    if (lowerSql.startsWith("select")) {
                        QueryResult result = app.query(sql);
                        resultTable.setQueryResult(result);
                    } else if (lowerSql.startsWith("use")) {
                        app.updateCatalog(sql); // Cambia la base de datos para la conexion actual.
                        JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Base de datos cambiada correctamente.");
                    } else if (lowerSql.startsWith("drop") || lowerSql.startsWith("create")) {
                        app.update(sql);
                        JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Comando de estructura ejecutado correctamente.");
                    } else if (lowerSql.startsWith("alter")) {
                        app.update(sql);
                        JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Comando ALTER ejecutado correctamente.");
                    } else if (lowerSql.startsWith("insert") || lowerSql.startsWith("update") || lowerSql.startsWith("delete")) {
                        int affected = app.update(sql);
                        JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Filas afectadas: " + affected);
                    } else {
                        JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Comando no reconocido o no soportado.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(DatabaseAdminPanel.this, "Error al ejecutar SQL: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }finally {
                	// Para que no se cierren los nodos de arbol cuando se hace un select. Los demas modifican, por ende se tiene que recargar si o si.
                	if (!lowerSql.startsWith("select")) queryCallback.run();          
                }
			}
		});
        
        // Armado de UI:
        buttonPanel.add(executeButton);
        buttonPanel.add(clearButton);
        
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
		add(resultTable, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
    }
    
    /**
     * Si esta conectado habilita el boton ejecutar.
     */
    public void updateConnectionState(boolean isConnected) {
    	this.isConnected = isConnected;
    	executeButton.setEnabled(isConnected);
    }
    
    // Selecciona una tabla que se le pasa por parametro.
    public void selectTable(String newValue) {
    	queryArea.setText("SELECT * FROM " + newValue + ";");
    	executeButton.doClick();
    }
    
    // getters y setters   
    public JTextArea getQueryArea() {
        return queryArea;
    }
    
    public PaginatedTablePanel getResultTable() {
        return resultTable;
    }

    public JButton getExecuteButton() {
        return executeButton;
    }

    public JButton getClearButton() {
        return clearButton;
    }
} 

