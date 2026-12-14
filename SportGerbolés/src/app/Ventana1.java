package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Ventana1 extends JPanel{
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
    private JComboBox<String> cmbCuota;
    
    private JTable tabla;
    private DefaultTableModel modelo;
    
    //referencia a la ventana de actividades
    private static Ventana2 panelActividades;
 
    public Ventana1(Ventana2 panelActividades) {
        this.panelActividades = panelActividades;
        
        //panel del formulario
        JPanel panel = new JPanel(new GridBagLayout());
        setLayout(new BorderLayout());
        //añade el formulario arriba
        add(panel, BorderLayout.NORTH);

        //objeto que controla la posición de componentes
        GridBagConstraints c = new GridBagConstraints();
        //márgenes entre componentes
        c.insets = new Insets(5, 5, 5, 5);
        //alineacion izquierda
        c.anchor = GridBagConstraints.WEST;
 
        //fila 0 nombre
        //se coloca en la primera columna
        c.gridx = 0;
        //se coloca en la primera fila
        c.gridy = 0;
        //la etiqueta no ocupará espacio horizontal extra aunque la ventana se haga más grande
        c.weightx = 0.0;
        //mantiene su tamaño normal
        c.fill = GridBagConstraints.NONE;
        //crea la etiqueta en la posicion indicada
        panel.add(new JLabel("Nombre:"), c);
 
        //fila 0 nombre (campo de texto)
        txtNombre = new JTextField(20);
        //se coloca en la segunda columna, a la derecha
        c.gridx = 1;
        //puede ocupar el espacio que sobre
        c.weightx = 1.0;
        //el campo se estira para aprovechar el ancho 
        c.fill = GridBagConstraints.HORIZONTAL;
        //añade el campo de texto al panel
        panel.add(txtNombre, c);
 
        //fila 1 apellidos
        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Apellidos:"), c);
 
        //fila 1 apellidos
        txtApellidos = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtApellidos, c);
 
        //fila 2 teléfono
        c.gridx = 0;
        c.gridy = 2;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Teléfono:"), c);
 
        //fila 2 teléfono
        txtTelefono = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtTelefono, c);
        
        //fila 3 edad
        c.gridx = 0;
        c.gridy = 3;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Edad:"), c);
 
        //fila 3 edad
        txtEdad = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtEdad, c);
        
        //fila 4 tipo de cuota
        c.gridx = 0;
        c.gridy = 4;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Tipo de cuota:"), c);
 
        //fila 4 tipo de cuota
        //creamos array de las cuotas
        String[] cuotas = {"", "Básica", "Completa", "Estudiante"};
        cmbCuota = new JComboBox<String>(cuotas);
        c.gridx = 1;
        panel.add(cmbCuota, c);
            
        //tabla
        //creamos un array de los títulos que aparecen en la cabecera de la tabla
        String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
        //el 0 indica que comienza sin filas
        modelo = new DefaultTableModel(columnas, 0);
        //creamos tabla utilizando el modelo
        tabla = new JTable(modelo);
        //altura
        tabla.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);
        
        //fila 5 boton para añadir un nuevo socio
        JButton btnAlta = new JButton("Alta");
        c.gridx = 0;
        c.gridy = 5;
        //indica cuantas columnas ocupa
        c.gridwidth = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(btnAlta, c);
 
        btnAlta.addActionListener(new ActionListener() {
            @Override
            //se ejecuta cuando pulse el boton
            public void actionPerformed(ActionEvent e) {
            	//comprueba que todos los campos estén rellenos
            	if (!comprobarCampos()) {
                    return;
                }
            	//obtiene el texto escrito en el campo y lo guarda en la variable
                String nombre = txtNombre.getText().toString();
                String apellidos = txtApellidos.getText().toString();
                String telefono = txtTelefono.getText().toString();
                String edad = txtEdad.getText().toString();
                //obtiene la opcion seleccionada en el comboBox y lo guarda
                String cuotas = cmbCuota.getSelectedItem().toString();
                //comprueba que no exista ya el socio
                if (socioDuplicado(nombre, apellidos, telefono)) {
                    return;
                }
                //añade una nueva fila al modelo de la tabla con los datos introducidos por el usuario
                modelo.addRow(new Object[] {nombre, apellidos, telefono, edad, cuotas});
                //añade el socio al comboBox de la ventana2 para poder seleccionarse al hacer reservas
                panelActividades.añadirSocio(nombre, apellidos);
            }
        });
        
        //fila 5 boton modificar
        JButton btnModificar = new JButton("Modificar");
        c.gridx = 1;
        c.gridy = 5;
        c.gridwidth = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(btnModificar, c);
        
        //detecta cambios en la seleccion de filas
        tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			
			@Override
			public void valueChanged(ListSelectionEvent e) {
				//obtiene la fila seleccionada de la tabla
				int fila = tabla.getSelectedRow();
				
				//si no hay ninguna fila seleccionada, termina el método
			    if (fila == -1) {
			        return;
			    }
			    //copia el valor de la columna al campo
                txtNombre.setText(modelo.getValueAt(fila, 0).toString());
                txtApellidos.setText(modelo.getValueAt(fila, 1).toString());
                txtTelefono.setText(modelo.getValueAt(fila, 2).toString());
                txtEdad.setText(modelo.getValueAt(fila, 3).toString());
                //selecciona en el comboBox la cuota elegida
                cmbCuota.setSelectedItem(modelo.getValueAt(fila, 4));
			}
		});
        
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	//obtiene la fila seleccionada de la tabla
            	int fila = tabla.getSelectedRow();
            	
            	//si no hay ninguna fila seleccionada, muestra un aviso
                if (fila == -1) {
                    mostrarAviso("Selecciona un socio que quieras modificar");
                    return;
                }
                //guarda los datos actuales del socio antes de modificarlo
                //cuando se modifica también se cambia en ventana2
                String nombreAntiguo = modelo.getValueAt(fila, 0).toString();
                String apellidosAntiguos = modelo.getValueAt(fila, 1).toString();
                
                //obtiene los nuevos datos escritos en el formulario
                String nombre = txtNombre.getText().toString();
                String apellidos = txtApellidos.getText().toString();
                String telefono = txtTelefono.getText().toString();
                String edad = txtEdad.getText().toString();
                String cuotas = cmbCuota.getSelectedItem().toString();

                //modifica los datos de la fila seleccionada
                modelo.setValueAt(nombre, fila, 0);
                modelo.setValueAt(apellidos, fila, 1);
                modelo.setValueAt(telefono, fila, 2);
                modelo.setValueAt(edad, fila, 3);
                modelo.setValueAt(cuotas, fila, 4);
                
                //actualiza también el socio en la ventana2
                panelActividades.modificarSocio(nombreAntiguo, apellidosAntiguos, nombre, apellidos);
            }
        });
        
        //Fila 5: boton eliminar
        JButton btnEliminar = new JButton("Eliminar");
        c.gridx = 2;
        c.gridy = 5;
        c.gridwidth = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(btnEliminar, c);
        
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	//obtiene la fila seleccionada de la tabla
	            int fila = tabla.getSelectedRow();
	
	            //si no hay ninguna fila seleccionada, muestra un aviso
	            if (fila == -1) {
	                mostrarAviso("Selecciona el socio que quieres eliminar");
	                return;
	            }
	            //obtiene los datos del socio seleccionado en la tabla
	            //cuando se elimina también se borra en ventana2
	            String nombre = modelo.getValueAt(fila, 0).toString();
	            String apellidos = modelo.getValueAt(fila, 1).toString();

	            //muestra ventana de confirmación antes de eliminar el socio
	            int respuesta = JOptionPane.showConfirmDialog(
	                    Ventana1.this,
	                    "¿Quieres eliminar a " + nombre + "?",
	                    "Confirmar eliminación",
	                    JOptionPane.YES_NO_OPTION);
	            //si el usuario pulsa si
	            if (respuesta == JOptionPane.YES_OPTION) {
	            	//elimina la fila seleccionada de la tabla
	                modelo.removeRow(fila);
	                //deselecciona cualquier fila de la tabla
	                tabla.clearSelection();
	                //limpia los campos
	                txtNombre.setText("");
	                txtApellidos.setText("");
	                txtTelefono.setText("");
	                txtEdad.setText("");
	                //vuelve a la primera opción del comboBox
	                cmbCuota.setSelectedIndex(0);
	                //coloca el cursor en el campo nombre
	                txtNombre.requestFocusInWindow();
	                
	                //elimina también el socio de la ventana2
	                panelActividades.eliminarSocio(nombre, apellidos);
	            }
            }
        });
    }
    private boolean socioDuplicado(String nombre, String apellidos, String telefono) {
        //recorre todas las filas de la tabla
    	for (int i = 0; i < modelo.getRowCount(); i++) {
    		//obtiene los datos de la fila actual
            String nombreTabla = modelo.getValueAt(i, 0).toString();
            String apellidosTabla = modelo.getValueAt(i, 1).toString();
            String telefonoTabla = modelo.getValueAt(i, 2).toString();
            //comprueba si ese teléfono ya existe
            if (telefono.equals(telefonoTabla)) {
            	//si existe muestra un aviso
                mostrarAviso("Ya existe un socio con ese teléfono");
                //devuelve true porque ya esta duplicado
                return true;
            }
            //comprueba si coinciden nombre y apellidos
            if (nombre.equalsIgnoreCase(nombreTabla) && apellidos.equalsIgnoreCase(apellidosTabla)) {
            	//si existe muestra un aviso
                mostrarAviso("Ya existe un socio con ese nombre y apellidos");
                //devuelve true porque ya esta duplicado
                return true;
            }
        }
    	//devuelve false si no esta duplicado
        return false;
    }
    
    private boolean comprobarCampos() {
    	//obtiene los datos introducidos por el usuario
    	String nombre = txtNombre.getText().toString();
        String apellidos = txtApellidos.getText().toString();
        String telefono = txtTelefono.getText().toString();
        String edad = txtEdad.getText().toString();
        String cuotas = cmbCuota.getSelectedItem().toString();
        
        //comprueba si el campo está vacio
        if (nombre.isEmpty()) {
            mostrarAviso("Escribe el nombre del socio");
            //coloca el cursor en el campo nombre
            txtNombre.requestFocusInWindow();
            //devuelve false porque falta información
            return false;
        }
        
        if (apellidos.isEmpty()) {
            mostrarAviso("Escribe el apellido del socio");
            txtApellidos.requestFocusInWindow();
            return false;
        }
        
        if (telefono.isEmpty()) {
            mostrarAviso("Escribe el telefono del socio");
            txtTelefono.requestFocusInWindow();
            return false;
        }
        
        if (edad.isEmpty()) {
            mostrarAviso("Escribe la edad del socio");
            txtEdad.requestFocusInWindow();
            return false;
        }
        if (cuotas.isEmpty()) {
            mostrarAviso("Selecciona la cuota del socio");
            cmbCuota.requestFocusInWindow();
            return false;
        }
        //si todos los campos son válidos devuelve true
    	return true;
    }
    
    private void mostrarAviso(String mensaje){
    	//muestra cuadro de dialogo
    	JOptionPane.showMessageDialog(
    			this, mensaje, "Revisa los datos",
                JOptionPane.WARNING_MESSAGE);
    }
 
    public static void main(String[] args) {
        Ventana1 ventana = new Ventana1(panelActividades);
        ventana.setVisible(true);
    }
}