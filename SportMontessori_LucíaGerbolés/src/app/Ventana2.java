package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Ventana2 extends JPanel{
	private JComboBox<String> cmbSocioExiste;
	private JComboBox<String> cmbActividad;
	private JComboBox<String> cmbDia;
	private JTextField txtPlazas;
	
	public Ventana2() {
        //catalogo de actividades
        JPanel panel = new JPanel(new GridBagLayout());
        //setLayout(new BorderLayout());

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
        //add(scrollTabla, BorderLayout.CENTER);
        
        setLayout(new BorderLayout());

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);
        panelPrincipal.add(panel, BorderLayout.SOUTH);

        add(panelPrincipal, BorderLayout.CENTER);
        
        //formulario de reserva
        //Socio
        c.gridx = 0;
        c.gridy = 0;
        panel.add(new JLabel("Socio:"), c);
        
        c.gridx = 1;
        c.gridy = 0;
        cmbSocioExiste = new JComboBox<>();
        panel.add(cmbSocioExiste, c);
        
        // Actividad
        c.gridx = 0;
        c.gridy = 1;
        panel.add(new JLabel("Actividad:"), c);

        String[] actividades = {"Yoga", "Spinning", "Pilates", "CrossFit"};
        cmbActividad = new JComboBox<>(actividades);

        c.gridx = 1;
        panel.add(cmbActividad, c);
        
        // Día
        c.gridx = 0;
        c.gridy = 2;
        panel.add(new JLabel("Día:"), c);

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes",
                "Sábado", "Domingo"};
        cmbDia = new JComboBox<>(dias);
        
        c.gridx = 1;
        panel.add(cmbDia, c);

        // Plazas
        c.gridx = 0;
        c.gridy = 3;
        panel.add(new JLabel("Número de plazas:"), c);

        txtPlazas = new JTextField(10);

        c.gridx = 1;
        panel.add(txtPlazas, c);
        
        //botón reservar
        JButton btnReservar = new JButton("Reservar");
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        panel.add(btnReservar, c);
        
        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String socio = cmbSocioExiste.getSelectedItem().toString();
                String actividad = cmbActividad.getSelectedItem().toString();
                String dia = cmbDia.getSelectedItem().toString();
                String plazas = txtPlazas.getText();

                int aforoMaximo = 0;
                switch (actividad) {
                    case "Yoga":
                        aforoMaximo = 20;
                        break;
                    case "Spinning":
                        aforoMaximo = 10;
                        break;
                    case "Pilates":
                        aforoMaximo = 15;
                        break;
                    case "CrossFit":
                        aforoMaximo = 30;
                        break;
                }

                int plazasSolicitadas = Integer.parseInt(plazas);
                if (plazasSolicitadas > aforoMaximo) {
                    JOptionPane.showMessageDialog(Ventana2.this,
                            "No hay plazas suficientes para esa actividad");
                    return;
                }

                JOptionPane.showMessageDialog(
                        Ventana2.this,
                        "Reserva realizada\n\n"
                        + "Socio: " + socio
                        + "\nActividad: " + actividad
                        + "\nDía: " + dia
                        + "\nPlazas: " + plazas);
            }
        });
	}
	
	public void añadirSocio(String nombre, String apellidos) {
        cmbSocioExiste.addItem(nombre + " " + apellidos);
    }
	
	public static void main(String[] args) {
	        Ventana2 ventana = new Ventana2();
	        ventana.setVisible(true);
	}
}
