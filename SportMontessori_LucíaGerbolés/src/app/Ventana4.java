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
    private Ventana2 panelActividades;
    private Timer timer;

    private int ocupacion = 0;
    private int destino = 0;

    public Ventana4(Ventana2 panelActividades) {
        this.panelActividades = panelActividades;

        setLayout(new BorderLayout());

        String[] actividades = {
                "Yoga",
                "Spinning",
                "Pilates",
                "CrossFit",
                "Zumba",
                "Natación"
        };

        cmbActividad = new JComboBox<>(actividades);
        add(cmbActividad, BorderLayout.NORTH);
        cmbActividad.setSelectedIndex(0);

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ocupacion < destino) {
                    ocupacion++;

                } else if (ocupacion > destino) {
                    ocupacion--;
                }
                else {
                	timer.stop();
                }
                repaint();
            }
        });

        cmbActividad.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String actividad = cmbActividad.getSelectedItem().toString();

                switch (actividad) {

                case "Yoga":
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
                timer.start();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        if(ocupacion < 40) {
            g2.setColor(Color.GREEN);
        }
        else if(ocupacion < 80) {
            g2.setColor(Color.ORANGE);
        }
        else {
            g2.setColor(Color.RED);
        }

        g2.fillRect(100, 300 - ocupacion * 2, 80, ocupacion * 2);
        g2.setColor(Color.BLACK);
        g2.drawRect(100, 100, 80, 200);
        g2.drawString("Ocupación: " + ocupacion + "%", 80, 340);
    }

	public static void main(String[] args) {
		

	}

}
