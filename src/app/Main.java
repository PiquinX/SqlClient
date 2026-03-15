package app;


import ui.SqlClientPanel;
import utils.Icons;

import java.awt.Dimension;

import javax.swing.*;

import appLayer.AppLayer;

public class Main {
	/**
	 * Crea una instancia de appLayer y setea el SqlClientPanel como Content del frame y lo configura.
	 * @param args
	 */
    public static void main(String[] args) {
    	AppLayer app = new AppLayer();
        JFrame frame = new JFrame("SQL Client");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setIconImage(Icons.dataBaseIcon.getImage());
        frame.setContentPane(new SqlClientPanel(app));
        frame.pack();
        frame.setMinimumSize(new Dimension(800, 400));
        frame.setVisible(true);
        
     // Cierra la conexión cuando se cierra la ventana
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                app.disconnect();
                System.out.println("[INFO] Conexión cerrada al salir de la app.");
            }
        });
    }
}
