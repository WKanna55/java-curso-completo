package pkg49_gui.graficos;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
public class MiFrame extends JFrame {
    
    //podemos Usar JFrame como clase principal y una nueva clase "MiFrame" como clase
    //hija con el fin de ahorrar espacio
    
    MiFrame(){
            
        this.setTitle("Titulo del frame aqui");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        /* al hacer click en el boton cerrar se cerrará el programa
                (JFrame.EXIT_ON_CLOSE)
           igualmente se´puede ocultar o no hacer nada al apretar ese boton
                con (JFrame.HIDE_ON_CLOSE) o (JFrame.DON_NOTHING_ON_CLOSE)
        */
        this.setResizable(false); // impide que se modifique el tamaño del this
        this.setSize(420,420); 
           // establece la dimension en e eje x e (-)y
        this.setVisible(true); // hace visible el this
        
        ImageIcon imagen = new ImageIcon("logo.png"); // crea un objeto ImagenIcono
        this.setIconImage(imagen.getImage()); // cambia el icono del this(marco)
        
        this.getContentPane().setBackground(new Color(0xF15F8F)); 
        /* cambia el color de fondo, de estas maneras 
            Color.green o red, colores simples o 
            new Color(r,g,b) colores rgb o 
            new Color(0xFFFFFF) colores hexadecimales (en este ejemplo blanco)
        */
    
    }
}
