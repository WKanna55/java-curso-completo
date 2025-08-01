package pkg073_2danimaciones;

import javax.swing.*;

public class MiFrame extends JFrame{
    MiPanel panel;
    
    MiFrame(){
        panel = new MiPanel();
		
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.add(panel);
	this.pack();
	this.setLocationRelativeTo(null);
	this.setVisible(true);
        
        
        
    }
    
}
