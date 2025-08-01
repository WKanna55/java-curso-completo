package usoetiquetas;
import java.awt.Font;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;
public class Etiquetas {
    public static void main(String[] args) {
        
        ImageIcon imagen = new ImageIcon("foto.jpg");
        Border borde = BorderFactory.createLineBorder(Color.green, 3);
        
        JLabel label = new JLabel();//crea un label(etiqueta)
        label.setText("WHITOUT FEAR"); // ingresa texto a la etiqueta
        label.setIcon(imagen);// ingresa una imagen a la etiqueta
        label.setHorizontalTextPosition(JLabel.CENTER);
            // posiciona el texto de forma horizontal en el centro (.CENTER)
            // tambien se puede izquierda o derecha (.RIGHT O .LEFT)
            // con respecto a la imagen
        label.setVerticalTextPosition(JLabel.TOP);
            // posiciona el texto de forma vertical en la cima (.TOP)
            // tambien se puede en el centro o debajo (.CENTER O .BOTTOM)
        label.setForeground(Color.green);// cambiar el color del texto
        label.setFont(new Font("MV Boli", Font.BOLD, 20));
            // agrega la fuente (tipo, estilo y tamaño) que va a usar el texto
        label.setIconTextGap(-5);
            // establece la brecha(GAP) entre texto e imagen
        label.setBackground(Color.black); // añade color al fondo de la etiqueta
        label.setOpaque(true);
        label.setBorder(borde);
        label.setVerticalAlignment(JLabel.CENTER);
            //
        label.setHorizontalAlignment(JLabel.CENTER);
        //label.setBounds(100,100,250,250);
            //establece x e y posicion dentro del frame asi como dimensiones
        
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setSize(500,500);
        //frame.setLayout(null);
            // desactiva el administrador de diseño por defecto (vinculado con .setBounds)
        frame.setVisible(true);
        frame.add(label);
        frame.pack();
            //empaqueta lo que tiene el frame y acmoda el tamaño segun lo q contiene
            // siempre debe ir despues del metodo .add sino bug
    }
    
}
