package ui;

import javax.swing.*;

import appLayer.AppLayer;
import ui.centralPanel.CentralPanelController;
import ui.favoriteConnectionManager.FavoriteListPanel;
import ui.rightPanel.TablesTree;
import utils.Icons;

import java.awt.*;

public class SqlClientPanel extends JPanel {

    private final AppLayer app;
    private final FavoriteListPanel favoriteListPanel;
    private final CentralPanelController centralPanel;

    public SqlClientPanel(AppLayer app) {
        this.app = app;
        setLayout(new BorderLayout());

        // Lista de favoritos.
        favoriteListPanel = new FavoriteListPanel(app);
        JScrollPane favoriteScrollPane = new JScrollPane(favoriteListPanel);
        // Evitar cambios indeseados de size en la UI.
        favoriteScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        favoriteScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        // Header con Botón toggle.
        JButton toggleButton = new JButton(Icons.toggleMenuIcon);
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.add(toggleButton);
        add(headerPanel, BorderLayout.NORTH);
        

        // SideBar a la izquierda.
        JPanel leftSidebar = new JPanel(new BorderLayout());
        leftSidebar.setMinimumSize(new Dimension(1000, 0));
        leftSidebar.add(favoriteScrollPane, BorderLayout.CENTER);

        // Árbol de Tablas.
        TablesTree rightPanel = new TablesTree(app);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setPreferredSize(new Dimension(200, 0));
        
        // Panel central.
        centralPanel = new CentralPanelController(app, favoriteListPanel::refresh, rightPanel::refresh, favoriteListPanel::setIsPopUpVisible);
        
        // Asignamos callbacks.
        rightPanel.setTableCallback(centralPanel::selectTable);
        favoriteListPanel.setSelectConnection(centralPanel::setConnection);

        // Dividir central y Arbol de Tablas(derecha). 
        JSplitPane centerRightSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, centralPanel, rightPanel);
        centerRightSplit.setResizeWeight(0.5);

        add(leftSidebar, BorderLayout.WEST);
        add(centerRightSplit, BorderLayout.CENTER);

        // Acción toggle para mostrar y ocultar sideBar.
        toggleButton.addActionListener(e -> {
        	leftSidebar.setVisible(!leftSidebar.isVisible());
        });
    }
}