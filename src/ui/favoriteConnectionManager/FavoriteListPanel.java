package ui.favoriteConnectionManager;

import favoriteConnection.model.*;
import ui.interfaces.OnSelectedConnection;

import javax.swing.*;

import appLayer.AppLayer;

import java.awt.*;
import java.util.List;

public class FavoriteListPanel extends JPanel {

    private final AppLayer app;
    private OnSelectedConnection selectConnection;
    private Boolean isPopUpVisible = true;

    public FavoriteListPanel(AppLayer app) {
        this.app = app;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setMaximumSize(new Dimension(300, 30));
    }

    /**
     * Obtiene los favoritos y crea un item por cada uno, revalida la ui y la repinta.
     */
    private void loadFavoritos() {
        removeAll();
        List<FavoriteConnection> favorites = app.showAllFavorites();
        if (favorites.isEmpty() || selectConnection == null) {
        	
        	JPanel emptyPanel = new JPanel();
            emptyPanel.setLayout(new BorderLayout());
            emptyPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
            JLabel emptyLabel = new JLabel("No hay conexiones favoritas");
            emptyPanel.add(emptyLabel, BorderLayout.CENTER);
            
            add(emptyPanel);
        } else {
            for (FavoriteConnection conn : favorites) {
                add(new FavoriteConnectionItem(conn, app, this, selectConnection, isPopUpVisible));
            }
        }
        revalidate();
        repaint();
    }

    /**
     * Refresca los favoritos llamando a un metodo.
     */
    public void refresh() {
    	loadFavoritos();
    }
    
    public void setSelectConnection(OnSelectedConnection selectConnection) {
    	this.selectConnection = selectConnection;
    	refresh();
    }
    
    public void setIsPopUpVisible(Boolean newValue){
    	isPopUpVisible = newValue;
    	refresh();
    }
}
