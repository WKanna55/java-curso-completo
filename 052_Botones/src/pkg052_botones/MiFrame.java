package pkg052_botones;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MiFrame extends JFrame implements ActionListener{
    
    JButton boton;
    JLabel label;
    
    public MiFrame(){
        
        boton = new JButton();
        boton.setBounds(100, 100, 250, 100);
        boton.addActionListener(this);
        /*
        //boton listener con expresion lambda, no implementar AL
        boton.addActionListener(e -> System.out.println("POO"));
        */
        boton.setText("Soy un boton");
        boton.setFocusable(false);
        boton.setBorder(BorderFactory.createEtchedBorder());
        boton.setFont(new Font("Consolas",Font.BOLD, 20));
        boton.setForeground(Color.blue);
        
        label = new JLabel();
        label.setBounds(100,230,250,40);
        
        
        /*----- frame basico -----*/
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);
        this.setVisible(true);
        this.setLayout(null);
        
        this.add(boton);
        this.add(label);
        
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == boton){
            System.out.println("POO");
            boton.setEnabled(false);
            label.setText("Soy un label");
            
        }
    }
    
}
