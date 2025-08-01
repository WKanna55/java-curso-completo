package pkg072_2dgraficosjava;
import java.awt.*;
import javax.swing.*;
public class MiFrame extends JFrame{
    
    MiPanel panel;
    
    MiFrame(){
        
        panel = new MiPanel();
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //this.setSize(500,500);
        
        this.add(panel);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        
    }

    
}
