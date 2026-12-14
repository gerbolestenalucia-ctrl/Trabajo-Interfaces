package app;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JPanel;

public class Ventana3 extends JPanel {
	public String tipoGrafica = "A";
	
	//opcion a
	public int[] reservasDia = new int[7];
	
	//opcion b
    public int yoga = 0;
    public int spinning = 0;
    public int pilates = 0;
    public int crossfit = 0;
    public int zumba = 0;
    public int natacion = 0;

    @Override
    protected void paintComponent(Graphics g) {
    	//limpia el panel antes de dibujarlo
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        //comprueba si está seleccionada la gráfica de lineas
        if(tipoGrafica.equals("A")) {
        	//opcion a
        	//array con los nombres de los dias de la semana
        	String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};
        	
        	//recorre los 7 dias
        	for(int i = 0; i < 7; i++) {
        		//calcula la posicion x
        	    int x = 100 + (i * 70);
        	    //calcula la posicion y
        	    int y = 300 - reservasDia[i] * 20;
        	    
        	    //dibuja un punto en la posicion
        	    g2.fillOval(x - 5, y - 5, 10, 10);
        	    //escribe el nombre del dia
        	    g2.drawString(dias[i], x, 320);
        	    
        	    //muestra el total de reservas de ese día
        	    g2.drawString("Total: " + reservasDia[i], x - 25, y - 15);
        	    
        	    //a partir del segundo punto se dibuja una linea
        	    if(i > 0) {
        	    	//posicion x del punto anterior
        	        int xAnterior = 100 + ((i - 1) * 70);
        	        //posicion y del punto anterior
        	        int yAnterior = 300 - reservasDia[i - 1] * 20;
        	        //dibuja la línea entre ambos puntos
        	        g2.drawLine(xAnterior, yAnterior, x, y);
        	    }
        	}
        }
        else {
	        //opcion b
        	//establece los colores para la barra
	        g2.setColor(Color.BLUE);
	        //dibuja la barra horizontal
	        //			x	 y	  ancho	  alto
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
	        
	        //texto
	        g2.setColor(Color.BLACK);
	        //muestra el nombre de cada actividad
	        g2.drawString("Yoga", 25, 63);
	        g2.drawString("Spinning", 25, 113);
	        g2.drawString("Pilates", 25, 163);
	        g2.drawString("CrossFit", 25, 213);
	        g2.drawString("Zumba", 25, 263);
	        g2.drawString("Natación", 25, 313);
	        
	        //total de reservas				//x	//y		
	        g2.drawString("Total: " + yoga, 500, 63);
	        g2.drawString("Total: " + spinning, 500, 113);
	        g2.drawString("Total: " + pilates, 500, 163);
	        g2.drawString("Total: " + crossfit, 500, 213);
	        g2.drawString("Total: " + zumba, 500, 263);
	        g2.drawString("Total: " + natacion, 500, 313);
        }
    }
    public static void main(String[] args) {
        Ventana3 ventana = new Ventana3();
        ventana.setVisible(true);
    }
}