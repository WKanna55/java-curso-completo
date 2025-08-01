package pkg068_keylisteneruso;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.*;
import javax.swing.*;
public class MiFrame extends JFrame implements KeyListener{
    
    JLabel label;
    ImageIcon icon;
    Icon iconoEscalado;
    
    public MiFrame(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);
        this.setLayout(null);
        this.addKeyListener(this);
  
        label = new JLabel();
        label.setBounds(0, 0, 100, 100);
        
        icon = new ImageIcon("src/rocket.png");
        iconoEscalado = new ImageIcon(icon.getImage().getScaledInstance(
                label.getWidth(), label.getHeight(), 
                Image.SCALE_DEFAULT));
        
        label.setIcon(iconoEscalado);
        //label.setBackground(Color.red);
        //label.setOpaque(true);
        this.getContentPane().setBackground(Color.white);
        this.add(label);
        this.setVisible(true);
        
    }

    @Override
    public void keyTyped(KeyEvent e) {
        //keyTyped = Se invoca cuando se escribe una tecla. Utiliza KeyChar, salida char
        switch(e.getKeyChar()){
            case 'a': label.setLocation(label.getX()-10, label.getY());
                break;
            case 's': label.setLocation(label.getX(), label.getY() + 10);
                break;
            case 'd': label.setLocation(label.getX()+10, label.getY());
                break;
            case 'w': label.setLocation(label.getX(), label.getY()-10);
                break;
        }
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
        //keyPressed = Se invoca cuando se presiona una tecla física. Utiliza KeyCode, salida int
        
        switch(e.getKeyCode()){
            case 37: label.setLocation(label.getX()-10, label.getY());
                break;
            case 40: label.setLocation(label.getX(), label.getY() + 10);
                break;
            case 39: label.setLocation(label.getX()+10, label.getY());
                break;
            case 38: label.setLocation(label.getX(), label.getY()-10);
                break;
        }
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        //keyReleased = llamado cada vez que se suelta un botón
        
        System.out.println("Tecla presionada: " + e.getKeyChar());
        System.out.println("Valor tecla presionada: " + e.getKeyCode());
        System.out.println("--------------------------------");
    }
}
