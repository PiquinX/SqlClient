package ui.favoriteConnectionManager;

import favoriteConnection.model.*;
import ui.interfaces.OnSelectedConnection;
import utils.Icons;
import exceptions.stringExceptions.*;
import exceptions.numberExceptions.*;

import javax.swing.*;

import appLayer.AppLayer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

class FavoriteConnectionItem extends JPanel {

	/**
	 * Crea un item con un boton que abre un dialogo para editar.
	 * @param conn, app, parent
	 */
    public FavoriteConnectionItem(FavoriteConnection conn, AppLayer app, FavoriteListPanel parent, OnSelectedConnection selectConnection, Boolean isPopUpVisible) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel label = new JLabel(
            String.format("%s  (%s:%d)", conn.getShortenedName(), conn.getConfig().getHost(), conn.getConfig().getPort())
        );
        add(label, BorderLayout.WEST);
        
        JButton options = new JButton(Icons.settingsIcon);
        options.addActionListener(e -> new UpdateFavoriteConnectionFormDialog(this, conn, app, parent::refresh));
        add(options, BorderLayout.EAST);
        
        // si el popUp esta habilitado lo muestra.
        if(isPopUpVisible) {
        	JPopupMenu popupMenu = new JPopupMenu();
        	JMenuItem selectItem = new JMenuItem("Seleccionar");
        	popupMenu.add(selectItem);
        	
        	// Evento que llama al callback para seleccionar una conexion.
        	selectItem.addActionListener(e -> selectConnection.select(conn.getConfig()));
        	
        	// Muestra el popUp cuando se clickea la conexionFav.
        	label.addMouseListener(new MouseAdapter() {
        		@Override
        		public void mouseClicked(MouseEvent e) {
        			popupMenu.show(label, e.getX(), e.getY());
        		}
        	});
        }

        setMaximumSize(new Dimension(Integer.MAX_VALUE, getPreferredSize().height));
    }
}
