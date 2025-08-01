package pkg071_draganddrop;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PanelArrastrar extends JPanel {

    ImageIcon imagen = new ImageIcon("src/pokemon.png");
    final int WIDTH = imagen.getIconWidth();
    final int HEIGHT = imagen.getIconHeight();
    Point imagenCorner;
    Point prevPt;
    
    public PanelArrastrar() {
        
        imagenCorner = new Point(0,0);
        ClickListener clicklistener = new ClickListener();
        DragListener draglistener = new DragListener();
        this.addMouseListener(clicklistener);
        this.addMouseMotionListener(draglistener);
        
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        imagen.paintIcon(this, g, (int)imagenCorner.getX(), (int)imagenCorner.getY());
            // fijar la imagen con el punto imagenCorner para luego redibujar este componente
    }
    
    
    private class ClickListener extends MouseAdapter{
        
        @Override
        public void mousePressed(MouseEvent e){
            prevPt = e.getPoint();
        }
        
    }
    
    private class DragListener extends MouseMotionAdapter {
        
        @Override
        public void mouseDragged(MouseEvent e){
            Point currentPt = e.getPoint();
            
            imagenCorner.translate( 
                    (int)(currentPt.getX() - prevPt.getX()),
                    (int)(currentPt.getY() - prevPt.getY()));
            
            prevPt = currentPt;
            repaint();
            
        }
    }
    
}
