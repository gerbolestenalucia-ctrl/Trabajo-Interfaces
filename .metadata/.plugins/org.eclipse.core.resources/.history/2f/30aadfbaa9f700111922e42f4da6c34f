package app;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class App {
	public static void main(String[] args) {
		
	JFrame ventanaPrincipal = new JFrame("Ventana Principal");
	ventanaPrincipal.setSize(1200,900);
	ventanaPrincipal.setLayout(new BorderLayout());
	ventanaPrincipal.setLocationRelativeTo(null);
	ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	JMenuBar barraMenu = new JMenuBar();
	
	JMenu menu = new JMenu("Archivo");
	barraMenu.add(menu);

	ventanaPrincipal.setJMenuBar(barraMenu);
	
	JTabbedPane panel= new JTabbedPane();
	
	Ventana3 panelGraficas= new Ventana3();
	Ventana2 panelActividades = new Ventana2(panelGraficas);
	Ventana1 panelSocios = new Ventana1(panelActividades);
	Ventana4 panelOcupacion = new Ventana4(panelActividades);

	panel.addTab("Gestion de socios", panelSocios);
	panel.addTab("Actividades y reservas", panelActividades);
	panel.addTab("Gráficas", panelGraficas);
	panel.addTab("Ocupación", panelOcupacion);
	
	ventanaPrincipal.add(panel);
	ventanaPrincipal.setVisible(true);
	
	}

}