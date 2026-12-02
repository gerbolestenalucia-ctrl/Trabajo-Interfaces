package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Ventana1 extends JFrame{
	//campos
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtTelefono;
	private JTextField txtEdad;
	private JTextField txtTipoCuota;
	
	//botones
	private JButton btnAlta;
	private JButton btnModificar;
	private JButton btnEliminar;
	
	//tabla
	private JTable tabla;
	private DefaultTableModel modelo;
	
	
	public Ventana1() {
		setTitle("Gestión de socios");
		setSize(800, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		JPanel panel = new JPanel(new GridBagLayout());
		//setContentPane(panel);
		//GridBagConstraints constantes = new GridBagConstraints();
		//constantes.insets = new Insets(5, 5, 5, 5);
		//constantes.anchor = GridBagConstraints.WEST;
		
		txtNombre = new JTextField();
		txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtEdad = new JTextField();
        
        panel.add(new JLabel("Nombre"));
        panel.add(txtNombre);
        
        panel.add(new JLabel("Apellidos"));
        panel.add(txtApellidos);
		
        panel.add(new JLabel("Teléfono"));
        panel.add(txtTelefono);
		
        panel.add(new JLabel("Edad"));
        panel.add(txtEdad);
        
        panel.add(new JLabel("Tipo cuota"));
        panel.add(txtTipoCuota);
        
        //tabla
        String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
        
        
        
	}
	

	public static void main(String[] args) {
		new Ventana1().setVisible(true);

	}

}
