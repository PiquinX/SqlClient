package utils;

import javax.swing.ImageIcon;

// Clase Icons con atributos estaticos para poder tener acceso global a los iconos sin tener que crear mas de una instancia por icono.
public class Icons {
	
	// Constructor privado para evitar instanciacion.
	private Icons() {}
	
	public static final ImageIcon toggleMenuIcon = new ImageIcon(Icons.class.getResource("/icons/16px/toggleMenuIcon.png"));
	public static final ImageIcon settingsIcon = new ImageIcon(Icons.class.getResource("/icons/16px/cogWheelIcon.png"));
	public static final ImageIcon editIcon = new ImageIcon(Icons.class.getResource("/icons/16px/editIcon.png"));
	public static final ImageIcon trashIcon = new ImageIcon(Icons.class.getResource("/icons/16px/trashIcon.png"));
	public static final ImageIcon openedFolderIcon = new ImageIcon(Icons.class.getResource("/icons/16px/openedFolderIcon.png"));
	public static final ImageIcon closedFolderIcon = new ImageIcon(Icons.class.getResource("/icons/16px/closedFolderIcon.png"));
	public static final ImageIcon dataBaseIcon = new ImageIcon(Icons.class.getResource("/icons/16px/databaseIcon.png"));
}
