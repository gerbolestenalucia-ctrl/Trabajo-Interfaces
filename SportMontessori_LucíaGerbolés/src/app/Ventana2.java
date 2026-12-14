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
	private JComboBox<String> cmbGrafica;
	private JTextField txtPlazas;
	
	private JTable tablaReservas;
	private DefaultTableModel modeloReservas;
	
	private int aforoYoga = 20;
	private int aforoSpinning = 10;
	private int aforoPilates = 15;
	private int aforoCrossFit = 30;
	private int aforoZumba = 45;
	private int aforoNatacion = 55;
	
	//referencia a la ventana de graficas
	private static Ventana3 panelGraficas;
	
	public Ventana2(Ventana3 panelGraficas) {
	    this.panelGraficas = panelGraficas;
        //catalogo de actividades
	    //panel del formulario
        JPanel panel = new JPanel(new GridBagLayout());

        //objeto que controla la posición de componentes
        GridBagConstraints c = new GridBagConstraints();
        //márgenes entre componentes
        c.insets = new Insets(5, 5, 5, 5);
        //alineacion izquierda
        c.anchor = GridBagConstraints.WEST;
        
        //array que contiene nombre de las columnas
        String[] columnas = {"Actividades", "Aforo"};
        //matriz que almacena los datos de la tabla
        Object[][] filas = {
        		{"Yoga", "20"},
        		{"Spinning", "10"},
        		{"Pilates", "15"},
        		{"CrossFit", "30"},
        		{"Zumba", "45"},
        		{"Natación", "55"}
        };
        
        //crea tabla
        JTable tabla = new JTable(filas, columnas);
        //altura
        tabla.setRowHeight(25);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        setLayout(new BorderLayout());
        add(scrollTabla, BorderLayout.NORTH);

        //crea panel central
        JPanel centro = new JPanel(new BorderLayout());
        centro.add(panel, BorderLayout.NORTH);
        
        add(centro, BorderLayout.CENTER);
        
        //formulario de reserva
        //socio
        //se coloca en la primera columna
        c.gridx = 0;
        //se coloca en la primera fila
        c.gridy = 0;
        //la etiqueta no ocupará espacio horizontal extra aunque la ventana se haga más grande
        c.weightx = 0.0;
        //mantiene su tamaño normal
        c.fill = GridBagConstraints.NONE;
        //crea la etiqueta en la posicion indicada
        panel.add(new JLabel("Socio:"), c);
        
        //se coloca en la segunda columna, a la derecha
        c.gridx = 1;
        //puede ocupar el espacio que sobre
        c.weightx = 1.0;
        cmbSocioExiste = new JComboBox<>();
        panel.add(cmbSocioExiste, c);
        
        //actividad
        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Actividad:"), c);
        
        //creamos array de las actividades
        String[] actividades = {"", "Yoga", "Spinning", "Pilates", "CrossFit", "Zumba", "Natación"};
        cmbActividad = new JComboBox<>(actividades);

        c.gridx = 1;
        c.weightx = 1.0;
        panel.add(cmbActividad, c);
        
        //día
        c.gridx = 0;
        c.gridy = 2;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Día:"), c);

        //creamos array de los dias
        String[] dias = {"", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        cmbDia = new JComboBox<>(dias);
        
        c.gridx = 1;
        c.weightx = 2.0;
        panel.add(cmbDia, c);

        //plazas
        c.gridx = 0;
        c.gridy = 3;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Número de plazas:"), c);
        
        txtPlazas = new JTextField(10);
        c.gridx = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtPlazas, c);
        
        //opciones de la grafica
        c.gridx = 0;
        c.gridy = 4;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Gráfica:"), c);
        
        //creamos array de las opciones de la grafica
        String[] opcionesGrafica = {"", "Opción A - Líneas", "Opción B - Barras"};
        cmbGrafica = new JComboBox<>(opcionesGrafica);
        
        c.gridx = 1;
        c.weightx = 3.0;
        panel.add(cmbGrafica, c);
        
        cmbGrafica.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
            	//obtiene la opcion seleccionada
            	String opcion = cmbGrafica.getSelectedItem().toString();
            	//si el usuario selecciona la grafica de lineas 
                if(opcion.equals("Opción A - Líneas")) {
                	//guarda la A como tipo de grafica
                    panelGraficas.tipoGrafica = "A";
                }
                //si el usuario selecciona la grafica de barras 
                else if(opcion.equals("Opción B - Barras")) {
                	//guarda la B como tipo de grafica
                    panelGraficas.tipoGrafica = "B";
                }
                //vuelve a dibujar el panel de graficas con la nueva opcion seleccionada
                panelGraficas.repaint();
            }
        });
        
        //botón reservar
        JButton btnReservar = new JButton("Reservar");
        c.gridx = 0;
        c.gridy = 5;
        //indica cuantas columnas ocupa
        c.gridwidth = 1;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        panel.add(btnReservar, c);
        
        //array de titulos de la tabla
        String[] columnasReserva = {"Socio", "Actividad", "Día", "Plazas", "Gráfica"};
        
        //el 0 indica que comienza sin filas
        modeloReservas = new DefaultTableModel(columnasReserva, 0);
        //creamos tabla utilizando el modelo
        tablaReservas = new JTable(modeloReservas);
        
        JScrollPane scrollReservas = new JScrollPane(tablaReservas);
        centro.add(scrollReservas, BorderLayout.CENTER);
        
        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	//obtiene el socio y la actividad seleccionado en el comboBox
                String socio = cmbSocioExiste.getSelectedItem().toString();
                String actividad = cmbActividad.getSelectedItem().toString();
                
                String dia = cmbDia.getSelectedItem().toString();
                switch(dia) {
                //se suma 1 al contador del dia que estemos
                case "Lunes":
                    panelGraficas.reservasDia[0]++;
                    break;
                case "Martes":
                    panelGraficas.reservasDia[1]++;
                    break;
                case "Miércoles":
                    panelGraficas.reservasDia[2]++;
                    break;
                case "Jueves":
                    panelGraficas.reservasDia[3]++;
                    break;
                case "Viernes":
                    panelGraficas.reservasDia[4]++;
                    break;
                case "Sábado":
                    panelGraficas.reservasDia[5]++;
                    break;
                case "Domingo":
                    panelGraficas.reservasDia[6]++;
                    break;
                }
                
                //obtiene el numero de plazas
                String plazas = txtPlazas.getText();
                //convierte el texto a numero entero
                int plazasSolicitadas = Integer.parseInt(plazas);
                switch (actividad) {
                    case "Yoga":
                    	//comprueba si se solicitan mas plazas de las disponibles
                        if(plazasSolicitadas > aforoYoga) {
                        	//si es asi, muestra un aviso
                        	JOptionPane.showMessageDialog(Ventana2.this,
                                    "Superas las plazas de la actividad de Yoga");
                            return;
                        }
                        //resta las plazas reservadas al aforo disponible
                        aforoYoga -= plazasSolicitadas;
                        //suma una reserva para la gráfica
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
                //repinta la grafica para mostrar los nuevos datos
                panelGraficas.repaint();
                //añade la reserva a la tabla
                modeloReservas.addRow(new Object[] {
                	    socio,
                	    actividad,
                	    dia,
                	    plazas,
                	    panelGraficas.tipoGrafica
                });
                //muestra un resumen de la reserva realizada
                JOptionPane.showMessageDialog(
                        Ventana2.this,
                        "Reserva realizada\n\n"
                        + "Socio: " + socio
                        + "\nActividad: " + actividad
                        + "\nDía: " + dia
                        + "\nPlazas: " + plazas
                        + "\nGráfica: " + panelGraficas.tipoGrafica);
            }
        });
        
        //boton eliminar
        JButton btnEliminarReserva = new JButton("Eliminar reserva");
        c.gridx = 1;
        c.gridy = 5;
        c.gridwidth = 1;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        panel.add(btnEliminarReserva, c);

        btnEliminarReserva.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
            	//obtiene la fila seleccionada de la tabla
            	int fila = tablaReservas.getSelectedRow();
            	
            	//si no hay ninguna reserva seleccionada, muestra un aviso
        	    if(fila == -1) {
        	        JOptionPane.showMessageDialog(
        	                Ventana2.this,
        	                "Selecciona una reserva");
        	        return;
        	    }
        	    //pregunta si quiere eliminar la reserva
        	    int respuesta = JOptionPane.showConfirmDialog(
        	            Ventana2.this,
        	            "¿Seguro que quieres eliminar esta reserva?",
        	            "Confirmar eliminación",
        	            JOptionPane.YES_NO_OPTION);

        	    //si pulsa No, no continúa
        	    if(respuesta != JOptionPane.YES_OPTION) {
        	        return;
        	    }
        	    //obtiene los datos de la reserva seleccionada
        	    String actividad = modeloReservas.getValueAt(fila, 1).toString();
        	    
        	    String dia = modeloReservas.getValueAt(fila, 2).toString();
        	    switch(dia) {
        	    case "Lunes":
        	    	//resta una reserva al contador
        	        panelGraficas.reservasDia[0]--;
        	        break;
        	    case "Martes":
        	        panelGraficas.reservasDia[1]--;
        	        break;
        	    case "Miércoles":
        	        panelGraficas.reservasDia[2]--;
        	        break;
        	    case "Jueves":
        	        panelGraficas.reservasDia[3]--;
        	        break;
        	    case "Viernes":
        	        panelGraficas.reservasDia[4]--;
        	        break;
        	    case "Sábado":
        	        panelGraficas.reservasDia[5]--;
        	        break;
        	    case "Domingo":
        	        panelGraficas.reservasDia[6]--;
        	        break;
        	    }
        	    //repinta la grafica para mostrar los nuevos datos
        	    panelGraficas.repaint();
        	    
           	 	int plazas = Integer.parseInt(modeloReservas.getValueAt(fila, 3).toString());
                switch (actividad) {
                case "Yoga":
                	//comprueba que haya al menos una reserva registrada
                    if(panelGraficas.yoga > 0) {
                    	//resta una reserva al contador de la grafica
                    	 panelGraficas.yoga--;
                    }
                    //devuelve las plazas al aforo disponible
                    aforoYoga += plazas;
                    break;
                case "Spinning":
                    if(panelGraficas.spinning > 0) {
                    	panelGraficas.spinning--;
                    }
                    aforoSpinning += plazas;
                    break;
                case "Pilates":
                    if(panelGraficas.pilates > 0) {
                        panelGraficas.pilates--;
                    }
                    aforoPilates += plazas;
                    break;
                case "CrossFit":
                    if(panelGraficas.crossfit > 0) {
                        panelGraficas.crossfit--;
                    }
                    aforoCrossFit += plazas;
                    break;
                case "Zumba":
                    if(panelGraficas.zumba > 0) {
                        panelGraficas.zumba--;
                    }
                    aforoZumba += plazas;
                    break;
                case "Natación":
                    if(panelGraficas.natacion > 0) {
                        panelGraficas.natacion--;
                    }
                    aforoNatacion += plazas;
                    break;
                }
                //repinta la grafica para mostrar los nuevos datos
                panelGraficas.repaint();
                //elimina la reserva seleccionada de la tabla
                modeloReservas.removeRow(fila);
                
                //muestra un mensaje confirmando que la reserva se ha eliminado
                JOptionPane.showMessageDialog(
                    Ventana2.this,
                    "Reserva eliminada");
            }
        });
	}
	
	public void añadirSocio(String nombre, String apellidos) {
		//añade el nombre y apellidos del socio
        cmbSocioExiste.addItem(nombre + " " + apellidos);
    }
	
	public void modificarSocio(String nombreAntiguo, String apellidosAntiguos, String nombreNuevo, String apellidosNuevos) {
		//construye el nombre completo antiguo
		String socioAntiguo = nombreAntiguo + " " + apellidosAntiguos;
		//construye el nombre completo nuevo
		String socioNuevo = nombreNuevo + " " + apellidosNuevos;
		//recorre todos los elementos
		for(int i = 0; i < cmbSocioExiste.getItemCount(); i++) {
			//comprueba si el elemento coincide con el socio antiguo
			if(cmbSocioExiste.getItemAt(i).equals(socioAntiguo)) {
				//elimina el socio antiguo
				cmbSocioExiste.removeItemAt(i);
				//inserta el nuevo nombre
				cmbSocioExiste.insertItemAt(socioNuevo, i);
				break;
			}
		}
	}
	
	public void eliminarSocio(String nombre, String apellidos) {
		//elimina el socio con el nombre y apellido coincide
        cmbSocioExiste.removeItem(nombre + " " + apellidos);
    }
	
	//getters para ventana 4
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
