package pkg071_draganddrop;
import javax.swing.JFrame;
public class MiFrame extends JFrame{
    
    PanelArrastrar panelArrastrar = new PanelArrastrar();
    
    public MiFrame(){
        this.add(panelArrastrar);
        this.setTitle("Demo de arrastrar y soltar");
        this.setSize(600,600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.setVisible(true);
    }
    
}
