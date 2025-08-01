package pkg073_2danimaciones;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class MiPanel extends JPanel implements ActionListener {
    final int PANEL_WIDTH = 500;
    final int PANEL_HEIGHT = 500;
    Image ball;
    //Image backgroundImage;
    Timer timer; //
    int xVelocity = 5;
    int yVelocity = 4;
    int x = 0;
    int y = 0;

    public MiPanel() {
        
        this.setPreferredSize(new Dimension(PANEL_WIDTH,PANEL_HEIGHT));
	this.setBackground(Color.white);
	ball = new ImageIcon("ball.png").getImage();	
	//backgroundImage = new ImageIcon("space.png").getImage();
	timer = new Timer(10, this);
	timer.start();
        
    }
    
    @Override
    public void paint(Graphics g) {
		
	super.paint(g); // pinta el fondo
		
	Graphics2D g2D = (Graphics2D) g;
		
	//g2D.drawImage(backgroundImage, 0, 0, null);
	g2D.drawImage(ball, x, y, null);
            // pinta la imagen
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(x>=PANEL_WIDTH-ball.getWidth(null) || x<0) {
            xVelocity = xVelocity * -1;
        } // si toca un borde del frame ivierte la velocidad 
	
        x = x + xVelocity; // muevo la imagen en el eje x
		
        if(y>=PANEL_HEIGHT-ball.getHeight(null) || y<0) {
            yVelocity = yVelocity * -1;
	} // si toca un borde del frame ivierte la velocidad 
	y = y + yVelocity; // muevo la imagen en el eje y
	repaint();
    }
    
    
}
