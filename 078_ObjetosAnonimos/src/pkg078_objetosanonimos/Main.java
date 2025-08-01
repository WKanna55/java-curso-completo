package pkg078_objetosanonimos;
import javax.swing.*;
import java.awt.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        ArrayList<JLabel> imagenes = new ArrayList<JLabel>();
        /*
	ImageIcon AC = new ImageIcon("src\\imagenes\\1.png");
	JLabel AClabel = new JLabel(AC);
	deck.add(AClabel);
	
	ImageIcon TwoC = new ImageIcon("src\\imagenes\\2.png");
	JLabel TwoClabel = new JLabel(TwoC);
	deck.add(TwoClabel);
	
	... se repetiria 10 veces para cada uno de las plantas :(
        */
        
        for(int i =1;i<=52;i++) {
            imagenes.add(new JLabel(new ImageIcon("src\\imagenes\\"+i+".png")));
            frame.add(imagenes.get(i-1));
	}
        
        //frame.add(imagenes.get(0));
	//frame.add(imagenes.get(1));
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420,420);
        frame.setLayout(new FlowLayout());
	frame.setVisible(true);
    }
    
}
