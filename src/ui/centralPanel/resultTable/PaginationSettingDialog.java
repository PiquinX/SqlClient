package ui.centralPanel.resultTable;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import exceptions.numberExceptions.InvalidRangeException;

public class PaginationSettingDialog {
	
	public PaginationSettingDialog(PaginatedTablePanel parent) {
        JTextField inputField = new JTextField(String.valueOf(parent.getRowsPerPage()), 5);

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(new JLabel("Filas por página:"), BorderLayout.WEST);
        panel.add(inputField, BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(
        		parent, panel, "Configuración de paginación",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                int newRowsPerPage = Integer.parseInt(inputField.getText());
                if (newRowsPerPage <= 0) throw new InvalidRangeException();

                parent.setRowsPerPage(newRowsPerPage);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(parent, "Por favor, ingresa un número válido mayor a 0.",
                        "Entrada inválida", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
	
	
}
