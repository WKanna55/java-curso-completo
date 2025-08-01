package panels;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JPanel;
public class Paneles {
    public static void main(String[] args) {
        
        // JPanel = un componente GUI que funciona como un contenedor 
        //          para contener otros componentes
        
        ImageIcon imagen = new ImageIcon("foto.png");
        JLabel label = new JLabel();
        label.setText("Generico");
        label.setIcon(imagen);
        //label.setVerticalAlignment(JLabel.BOTTOM); //con layout (Border, Flow, Grid)
        //label.setHorizontalAlignment(JLabel.RIGHT); //con layout (Border, Flow, Grid)
        label.setBounds(0,0,200,200); // sin layout (null)
        
        JPanel redPanel = new JPanel();
        redPanel.setBackground(Color.red);
        redPanel.setBounds(0,0,250,250);
        redPanel.setLayout(new BorderLayout());
        //redPanel.setLayout(null);
        
        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.blue);
        bluePanel.setBounds(250,0,250,250);
        bluePanel.setLayout(new BorderLayout());
        //bluePanel.setLayout(null);
        
        JPanel greenPanel = new JPanel();
            //se crea un panel, ojo tiene flowlayout
        greenPanel.setBackground(Color.green);
            //cambiar el color de fondo
        greenPanel.setBounds(0,250,500,250);
            // asignar una posicion y tamaño especificos dentro del frame
        greenPanel.setLayout(null);
        //greenPanel.setLayout(new BorderLayout());
            //ojo: BorderLayout es usado por los frames basicamente como vimos en el anterior
            //modulo centra y pega a la izaquierda los componentes
            //y ¿que layout usa los paneles? pues usan FlowLayout que centra y mantiee en
            //la cima (TOP) los componentes, ademas en una columna, si se llena esa columna
            // pasa a la otra columna, lo veremos más adelante

        JFrame frame = new JFrame();
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        greenPanel.add(label);
            // se puede añadir componentes al panel como si fuera un frame
        //redPanel.add(label);
        //bluePanel.add(label);
        frame.add(redPanel);
        frame.add(bluePanel);
        frame.add(greenPanel);
    }
    
}
