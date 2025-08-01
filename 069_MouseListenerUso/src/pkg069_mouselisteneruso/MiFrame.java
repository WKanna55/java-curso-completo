package pkg069_mouselisteneruso;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.*;
public class MiFrame extends JFrame implements MouseListener{
    
    JLabel label;
    
    public MiFrame(){
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setSize(500,500);
	this.setLayout(null);
        
        label = new JLabel();
	label.setBounds(0, 0, 100, 100);
	label.setBackground(Color.red);
	label.setOpaque(true);
	label.addMouseListener(this);//importante para agregar el nuevo ML
        
        this.add(label);
        this.setVisible(true);
        
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Se invoca cuando se ha hecho clic en el botón del mouse 
        // (presionado y soltado) en un componente
        
        System.out.println("Clicaste el mouse");
        label.setBackground(Color.pink);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // Se invoca cuando se presiona un botón del mouse sobre un componente
        
        System.out.println("presionaste el mouse");
        label.setBackground(Color.blue);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // Se invoca cuando se suelta un botón del mouse en un componente
        
        System.out.println("Soltaste el mouse");
        label.setBackground(Color.gray);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // Se invoca cuando el mouse ingresa a un componente
        
        System.out.println("Entraste en el label");
        label.setBackground(Color.cyan);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // Invocado cuando el mouse sale de un componente
        
        System.out.println("Saliste en el label");
        label.setBackground(Color.green);
    }
}
