package ui.rightPanel;

import connection.template.*;
import exceptions.connectionExceptions.DataAccessException;
import metadataModel.ColumnMetadata;
import metadataModel.TableMetadata;
import ui.interfaces.TableCallback;
import utils.Icons;
import appLayer.AppLayer;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class TablesTree extends JPanel {

    private final JTree tree;
    private final DefaultTreeModel treeModel;
    private final DefaultMutableTreeNode root;
    private final AppLayer appLayer;
    private final JTextPane statusText = new JTextPane();
    private final JScrollPane scrollPane;
    private TableCallback tableCallback;

    public TablesTree(AppLayer appLayer) {
        this.appLayer = appLayer;
        setLayout(new BorderLayout());

        // Mensaje de estado que aparece solo cuando no esta el arbol.
        statusText.setFont(statusText.getFont().deriveFont(Font.ITALIC));
        statusText.setEditable(false);
        statusText.setOpaque(false);
        statusText.setSize(getSize());

        // Árbol de tablas
        root = new DefaultMutableTreeNode("Tablas de la DB");
        treeModel = new DefaultTreeModel(root);
        tree = new JTree(treeModel);
        
        /*
         * El setear el cellRender sirve para renderizar los nodos de forma personalizada.
         * En este caso para que cambie el icono dependiendo de si esta abierto o cerrado.
         */
        tree.setCellRenderer(new DefaultTreeCellRenderer() {
            public Component getTreeCellRendererComponent(JTree tree, Object value,
                    boolean selected, boolean expanded, boolean leaf, int row, boolean hasFocus) {
                
                Component c = super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);
                
                if (leaf) return c;

                if (expanded) {
                    setIcon(Icons.openedFolderIcon);
                } else {
                    setIcon(Icons.closedFolderIcon);
                }

                return c;
            }
        });
        
        // scrollPane por si hay muchas tablas.
        scrollPane = new JScrollPane(tree);
        
        // Listener que se encarga de invocar a el callBack para hacer SELECT sobre la tabla clickeada dos veces.
        // Y de abrir o cerrar los nodos(ver los elementos de una tabla).
        tree.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	// Devuelve el row/path de una localizacion especificada.
                int row = tree.getRowForLocation(e.getX(), e.getY());
                TreePath path = tree.getPathForLocation(e.getX(), e.getY());

                if (path == null) return;

                // Devuelve el ultimo componente de un path. Si el elemento no es parte del arbol termina la funcion.
                Object node = path.getLastPathComponent();
                if (!(node instanceof DefaultMutableTreeNode)) return;

                // Realiza un casting explicito.
                DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) node;
                
                // dos clicks: 
                if (e.getClickCount() == 2) {
                	TreePath parentPath = path.getParentPath();
                	if (parentPath != null && parentPath.getLastPathComponent() == root) {
                		String tableName = selectedNode.getUserObject().toString();
                		tableCallback.UpdateTextArea(tableName);
                		
                		return;
                	}
                }

                // un click:
                if (e.getClickCount() == 1) {
                    if (tree.isExpanded(row)) {
                        tree.collapseRow(row);
                    } else {
                        tree.expandRow(row);
                    }
                }
            }
        });


        // Armado del panel.
        add(statusText, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadMetadata();
    }

    // Dependiendo del valor de metadata decide lo que se muestra.
    private void loadMetadata() {
        root.removeAllChildren();
        statusText.setText("");

        try {
            List<TableMetadata> metadata = appLayer.getDBMetadata();

            if (metadata == null) {
            	statusText.setText("Utilice el comando \"USE [DB_NAME];\" para ingresar a una base de datos o cree una.");
                scrollPane.setVisible(false);
                return;
            } else if (metadata.isEmpty()) {
                statusText.setText("La base de datos no tiene tablas.");
                scrollPane.setVisible(false);
                return;
            }

            for (TableMetadata table : metadata) {
                DefaultMutableTreeNode tableNode = new DefaultMutableTreeNode(table.tableName);
                for (ColumnMetadata col : table.columns) {
                    String nullable = col.isNullable ? "NULL" : "NOT NULL";
                    String colInfo = col.columnName + " (" + col.typeName + ", " + nullable + ")";
                    tableNode.add(new DefaultMutableTreeNode(colInfo));
                }
                root.add(tableNode);
            }

            treeModel.reload();
            scrollPane.setVisible(true);
        } catch (DataAccessException e) {
            statusText.setText(e.getMessage());
            scrollPane.setVisible(false);
            treeModel.reload(); 
        }
    }


    // Getters y setters:
    public void refresh() {
        loadMetadata();
    }

    public JTree getTree() {
        return tree;
    }
    
    public void setTableCallback(TableCallback tableCallback) {
    	this.tableCallback = tableCallback;
    }
}


