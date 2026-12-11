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
import javax.swing.table.DefaultTableModel;

public class Ventana2 extends JPanel{
	private JComboBox<String> cmbSocioExiste;
	private JComboBox<String> cmbActividad;
	private JComboBox<String> cmbDia;
	private JTextField txtPlazas;
	
	private JTable tablaReservas;
	private DefaultTableModel modeloReservas;
	
	private int aforoYoga = 20;
	private int aforoSpinning = 10;
	private int aforoPilates = 15;
	private int aforoCrossFit = 30;
	private int aforoZumba = 45;
	private int aforoNatacion = 55;
	
	private static Ventana3 panelGraficas;
	
	public Ventana2(Ventana3 panelGraficas) {
	    this.panelGraficas = panelGraficas;
        //catalogo de actividades
        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        
        String[] columnas = {"Actividades", "Aforo"};
        
        Object[][] filas = {
        		{"Yoga", "20"},
        		{"Spinning", "10"},
        		{"Pilates", "15"},
        		{"CrossFit", "30"},
        		{"Zumba", "45"},
        		{"Natación", "55"}
        };
        
        JTable tabla = new JTable(filas, columnas);
        tabla.setRowHeight(25);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        
        setLayout(new BorderLayout());

        add(scrollTabla, BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(panel, BorderLayout.NORTH);
        
        add(centro, BorderLayout.CENTER);
        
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

        String[] actividades = {"", "Yoga", "Spinning", "Pilates", "CrossFit", "Zumba", "Natación"};
        cmbActividad = new JComboBox<>(actividades);

        c.gridx = 1;
        panel.add(cmbActividad, c);
        
        // Día
        c.gridx = 0;
        c.gridy = 2;
        panel.add(new JLabel("Día:"), c);

        String[] dias = {"", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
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
        
        String[] columnasReserva = {
        	    "Socio",
        	    "Actividad",
        	    "Día",
        	    "Plazas"
        	};
        
        modeloReservas = new DefaultTableModel(columnasReserva, 0);
        tablaReservas = new JTable(modeloReservas);
        
        JScrollPane scrollReservas = new JScrollPane(tablaReservas);
        centro.add(scrollReservas, BorderLayout.CENTER);
        
        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String socio = cmbSocioExiste.getSelectedItem().toString();
                String actividad = cmbActividad.getSelectedItem().toString();
                String dia = cmbDia.getSelectedItem().toString();
                String plazas = txtPlazas.getText();

                int plazasSolicitadas = Integer.parseInt(plazas);
                
                switch (actividad) {
                    case "Yoga":
                        if(plazasSolicitadas > aforoYoga) {
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de Yoga");
                            return;
                        }
                        aforoYoga -= plazasSolicitadas;
                        panelGraficas.yoga++;
                        break;
                    case "Spinning":
                    	if(plazasSolicitadas > aforoSpinning) {
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de Spinning");
                            return;
                        }
                    	aforoSpinning -= plazasSolicitadas;
                        panelGraficas.spinning++;
                        break;
                    case "Pilates":
                    	if(plazasSolicitadas > aforoPilates) {
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de Pilates");
                            return;
                        }
                    	aforoPilates -= plazasSolicitadas;
                        panelGraficas.pilates++;
                        break;
                    case "CrossFit":
                    	if(plazasSolicitadas > aforoCrossFit) {
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de CrossFit");
                            return;
                        }
                    	aforoCrossFit -= plazasSolicitadas;
                        panelGraficas.crossfit++;
                        break;
                    case "Zumba":
                    	if(plazasSolicitadas > aforoZumba) {
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de Zumba");
                            return;
                        }
                    	aforoZumba -= plazasSolicitadas;
                    	panelGraficas.zumba++;
                    	break;
                    case "Natación":
                    	if(plazasSolicitadas > aforoNatacion) {
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de Natación");
                            return;
                        }
                    	aforoNatacion -= plazasSolicitadas;
                    	panelGraficas.natacion++;
                    	break;
                }
                panelGraficas.repaint();
                
                modeloReservas.addRow(new Object[] {
                	    socio,
                	    actividad,
                	    dia,
                	    plazas
                	});
                
                JOptionPane.showMessageDialog(
                        Ventana2.this,
                        "Reserva realizada\n\n"
                        + "Socio: " + socio
                        + "\nActividad: " + actividad
                        + "\nDía: " + dia
                        + "\nPlazas: " + plazas);
            }
        });
        
        JButton btnEliminarReserva = new JButton("Eliminar reserva");
        c.gridx = 1;
        c.gridy = 4;
        panel.add(btnEliminarReserva, c);

        btnEliminarReserva.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
        	 int fila = tablaReservas.getSelectedRow();
        	 
        	    if(fila == -1) {
        	        JOptionPane.showMessageDialog(
        	                Ventana2.this,
        	                "Selecciona una reserva");
        	        return;
        	    }

        	    String actividad = modeloReservas.getValueAt(fila, 1).toString();
           	 	int plazas = Integer.parseInt(modeloReservas.getValueAt(fila, 3).toString());

                switch (actividad) {
                case "Yoga":
                    if(panelGraficas.yoga > 0)
                        panelGraficas.yoga--;
                    
                    aforoYoga += plazas;
                    break;
                case "Spinning":
                    if(panelGraficas.spinning > 0)
                        panelGraficas.spinning--;
                    
                    aforoSpinning += plazas;
                    break;
                case "Pilates":
                    if(panelGraficas.pilates > 0)
                        panelGraficas.pilates--;
                    
                    aforoPilates += plazas;
                    break;
                case "CrossFit":
                    if(panelGraficas.crossfit > 0)
                        panelGraficas.crossfit--;
                    
                    aforoCrossFit += plazas;
                    break;
                case "Zumba":
                    if(panelGraficas.zumba > 0)
                        panelGraficas.zumba--;
                    
                    aforoZumba += plazas;
                    break;
                case "Natación":
                    if(panelGraficas.natacion > 0)
                        panelGraficas.natacion--;
                    
                    aforoNatacion += plazas;
                    break;
                }

                panelGraficas.repaint();
                modeloReservas.removeRow(fila);

                JOptionPane.showMessageDialog(
                    Ventana2.this,
                    "Reserva eliminada");
            }
        });
	}
	
	public void añadirSocio(String nombre, String apellidos) {
        cmbSocioExiste.addItem(nombre + " " + apellidos);
    }
	
	public void modificarSocio(String nombreAntiguo, String apellidosAntiguos, String nombreNuevo, String apellidosNuevos) {
		String socioAntiguo = nombreAntiguo + " " + apellidosAntiguos;
		String socioNuevo = nombreNuevo + " " + apellidosNuevos;
		for(int i = 0; i < cmbSocioExiste.getItemCount(); i++) {
			if(cmbSocioExiste.getItemAt(i).equals(socioAntiguo)) {
				cmbSocioExiste.removeItemAt(i);
				cmbSocioExiste.insertItemAt(socioNuevo, i);
				break;
			}
		}
	}
	
	public void eliminarSocio(String nombre, String apellidos) {
        cmbSocioExiste.removeItem(nombre + " " + apellidos);
    }
	
	public int getAforoYoga() {
	    return aforoYoga;
	}

	public int getAforoSpinning() {
	    return aforoSpinning;
	}

	public int getAforoPilates() {
	    return aforoPilates;
	}

	public int getAforoCrossFit() {
	    return aforoCrossFit;
	}

	public int getAforoZumba() {
	    return aforoZumba;
	}

	public int getAforoNatacion() {
	    return aforoNatacion;
	}
	
	public static void main(String[] args) {
	        Ventana2 ventana = new Ventana2(panelGraficas);
	        ventana.setVisible(true);
	}
}
