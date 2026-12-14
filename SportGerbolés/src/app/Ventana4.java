package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Ventana4 extends JPanel{
	private JComboBox<String> cmbActividad;
    private Timer timer;

    private int ocupacion = 0;
    private int destino = 0;
    
    //referencia a la ventana de actividades
    private static Ventana2 panelActividades;

    public Ventana4(Ventana2 panelActividades) {
        this.panelActividades = panelActividades;
        setLayout(new BorderLayout());

        //opciones del comboBox
        String[] actividades = {"", "Yoga", "Spinning", "Pilates", "CrossFit", "Zumba", "Natación"};

        cmbActividad = new JComboBox<>(actividades);
        //lo coloca en la parte superior
        add(cmbActividad, BorderLayout.NORTH);
        
        //crea un temporizador que se ejecuta cada 20 milisegundos
        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	//si la ocupacion actual es menor que el destino
                if (ocupacion < destino) {
                	//aumenta la ocupación poco a poco
                    ocupacion++;
                    //si la ocupación actual es mayor que el destino
                } else if (ocupacion > destino) {
                	//disminuye la ocupación poco a poco
                    ocupacion--;
                }
                else {
                	//detiene la animación
                	timer.stop();
                }
                //vuelve a dibujar el panel para mostrar el nuevo valor
                repaint();
            }
        });

        cmbActividad.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
            	//obtiene la actividad seleccionada
                String actividad = cmbActividad.getSelectedItem().toString();

                switch (actividad) {
                case "Yoga":
                	//calcula el porcentaje de ocupacion
                	//20 es el aforo maximo, getAforoYoga() devuelve las plazas libres que quedan
                	//multiplicamos por 100 para obtener el porcentaje y divide entre el aforo total
                    destino = ((20 - panelActividades.getAforoYoga()) * 100) / 20;
                    break;

                case "Spinning":
                    destino = ((10 - panelActividades.getAforoSpinning()) * 100) / 10;
                    break;

                case "Pilates":
                    destino = ((15 - panelActividades.getAforoPilates()) * 100) / 15;
                    break;

                case "CrossFit":
                    destino = ((30 - panelActividades.getAforoCrossFit()) * 100) / 30;
                    break;

                case "Zumba":
                    destino = ((45 - panelActividades.getAforoZumba()) * 100) / 45;
                    break;

                case "Natación":
                    destino = ((55 - panelActividades.getAforoNatacion()) * 100) / 55;
                    break;
                }
                //inicia la animacion de la barra de ocupacion
                timer.start();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        //si la ocupacion es menor del 40%, la barra sera verde
        if(ocupacion < 40) {
            g2.setColor(Color.GREEN);
        }
        //si la ocupacion esta entre el 40% y 80%, la barra sera naranja
        else if(ocupacion < 80) {
            g2.setColor(Color.ORANGE);
        }
        else {
        	//si la ocupación es del 80% o superior, la barra será roja
            g2.setColor(Color.RED);
        }
        
        //dibuja la barra de ocupacion
        //x posicion donde empieza la barra, la y hace que la barra crezca
        //ancho: ancho de la barra
        //alto: altura de la barra segun el porcentaje
        //			 x         y             ancho    alto
        g2.fillRect(100, 300 - ocupacion * 2, 80, ocupacion * 2);
        //dibuja el contorno
        g2.setColor(Color.BLACK);
        //dibuja el borde de la barra
        g2.drawRect(100, 100, 80, 200);
        //muestra el porcentaje actual de la ocupacion
        g2.drawString("Ocupación: " + ocupacion + "%", 80, 340);
    }

	public static void main(String[] args) {
		Ventana4 ventana = new Ventana4(panelActividades);
		ventana.setVisible(true);
	}

}
