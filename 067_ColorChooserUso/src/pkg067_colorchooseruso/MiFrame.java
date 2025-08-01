package pkg067_colorchooseruso;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;
public class MiFrame extends JFrame implements ActionListener{

    JButton boton;
    JLabel label;
    
    public MiFrame(){
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setLayout(new FlowLayout());
        
        boton = new JButton("Pick a color");
	boton.addActionListener(this);
		
	label = new JLabel();
	label.setBackground(Color.white);
	label.setText("This is some text :D");
	label.setFont(new Font("MV Boli",Font.PLAIN,100));
	label.setOpaque(true);
		
	this.add(boton);
	this.add(label);
	this.pack();
	this.setVisible(true);
        
    }
    
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == boton) {
            //JColorChooser colorChooser = new JColorChooser();
            
            Color color = JColorChooser.showDialog(null, "Pick a color...I guess", Color.black);
            
            label.setForeground(color); // cambia el color del texto al color seleccionado
            //label.setBackground(color); // cambia el color del fondo al color seleccionado
            
        }
    }
    
}
