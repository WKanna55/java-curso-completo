package pkg072_2dgraficosjava;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.JPanel;
import javax.swing.ImageIcon;

public class MiPanel extends JPanel {
    
    Image imagen;
    
    MiPanel(){
        imagen = new ImageIcon("src/imagenAnime.jpg").getImage();
        this.setPreferredSize(new Dimension(500,500));
        
    }
    
    @Override 
    public void paint(Graphics g){
        
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setPaint(Color.red); //color linea
        //g2d.setColor(Color.green); //color linea
        g2d.setStroke(new BasicStroke(5)); //ancho linea
        //g2d.drawLine(0, 0, 500, 500); // dibujar linea
        //g2d.drawRect(0, 0, 100, 200); // rectangulo bordes
        //g2d.fillRect(0, 0, 200, 300); // rectangulo lleno
        //g2d.drawOval(0, 0, 100, 100); // dibuja un circulo u ovalo bordes
        //g2d.fillOval(0, 0, 150, 300); // dibuja un circulo u ovalo llenos
        //g2d.drawArc(100, 100, 200, 200, 0, 180);
        
        /*//PokeBola
        g2d.fillArc(100, 100, 200, 200, 0, 180);
        
        g2d.setPaint(Color.white); //color linea
        g2d.fillArc(100, 100, 200, 200, 180, 180);
        
        g2d.fillOval(160, 160, 80, 80);
        
        g2d.setPaint(Color.black); //color linea
        g2d.drawOval(160, 160, 80, 80);
        */
        
        /* //poligonos
        int[] xPoints = {150,250,350};
        int[] yPoints = {300,150,300};
        //g2d.drawPolygon(xPoints, yPoints, 3);
        g2d.fillPolygon(xPoints, yPoints, 3);
        */
        
        /*
        //------- dibujar cadenas
        g2d.setFont(new Font("Ink Free", Font.BOLD, 60));
        g2d.drawString("I love *", 100, 100);
        */
        
        g2d.drawImage(imagen, 0, 0, null);
            //dibujar una imagen
    }
    
}
