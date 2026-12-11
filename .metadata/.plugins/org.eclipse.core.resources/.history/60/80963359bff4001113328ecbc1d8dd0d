package app;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JPanel;

public class Ventana3 extends JPanel {

    public int yoga = 0;
    public int spinning = 0;
    public int pilates = 0;
    public int crossfit = 0;
    public int zumba = 0;
    public int natacion = 0;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //falta el total
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(Color.BLUE);
        //						alto	ancho
        g2.fillRect(90, 50, yoga * 20, 20);

        g2.setColor(Color.RED);
        g2.fillRect(90, 100, spinning * 20, 20);

        g2.setColor(Color.GREEN);
        g2.fillRect(90, 150, pilates * 20, 20);

        g2.setColor(Color.ORANGE);
        g2.fillRect(90, 200, crossfit * 20, 20);

        g2.setColor(Color.MAGENTA);
        g2.fillRect(90, 250, zumba * 20, 20);

        g2.setColor(Color.CYAN);
        g2.fillRect(90, 300, natacion * 20, 20);
        
        g2.setColor(Color.BLACK);
        g2.drawString("Yoga", 25, 63);
        g2.drawString("Spinning", 25, 113);
        g2.drawString("Pilates", 25, 163);
        g2.drawString("CrossFit", 25, 213);
        g2.drawString("Zumba", 25, 263);
        g2.drawString("Natación", 25, 313);
        
         								//x	 //y		
        g2.drawString("Total: " + yoga, 250, 63);
        g2.drawString("Total: " + spinning, 250, 113);
        g2.drawString("Total: " + pilates, 250, 163);
        g2.drawString("Total: " + crossfit, 250, 213);
        g2.drawString("Total: " + zumba, 250, 263);
        g2.drawString("Total: " + natacion, 250, 313);
    }
}