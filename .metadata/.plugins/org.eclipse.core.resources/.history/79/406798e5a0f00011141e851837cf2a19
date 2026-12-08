package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Ventana2 extends JPanel{
	private JComboBox<String> cmbSocioExiste;
	
	public Ventana2() {
        
        JPanel panel = new JPanel(new GridBagLayout());
        setLayout(new BorderLayout());
        add(panel, BorderLayout.NORTH);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        
        String[] columnas = {"Actividades", "Aforo"};
        
        Object[][] filas = {
        		{"Yoga", "20"},
        		{"Spinning", "10"},
        		{"Pilates", "15"},
        		{"CrossFit", "30"}
        };
        
        JTable tabla = new JTable(filas, columnas);
        tabla.setRowHeight(25);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        add(scrollTabla, BorderLayout.CENTER);
        
        // Fila 0: etiqueta.
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Socio:"), c);
 
        // Fila 1: etiqueta.
        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Apellidos:"), c);
        
        
	}

	 public static void main(String[] args) {
	        Ventana2 ventana = new Ventana2();
	        ventana.setVisible(true);
	    }

}
