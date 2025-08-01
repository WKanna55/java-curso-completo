package pkg49_gui.graficos;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
public class Graficos {
    public static void main(String[] args) {
        
        //Jframe = es una ventana GUI (interfaz grafica de usuario) para añardir
        //         diferentes componentes graficos
        
        JFrame frame = new JFrame();  //crea un frame
        frame.setTitle("Titulo del frame aqui");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        /* al hacer click en el boton cerrar se cerrará el programa
                (JFrame.EXIT_ON_CLOSE)
           igualmente se´puede ocultar o no hacer nada al apretar ese boton
                con (JFrame.HIDE_ON_CLOSE) o (JFrame.DO_NOTHING_ON_CLOSE)
        */

        frame.setResizable(false); // impide que se modifique el tamaño del frame
        frame.setSize(420,420); 
           // establece la dimension en e eje x e (-)y
        frame.setVisible(true); // hace visible el frame
        
        ImageIcon imagen = new ImageIcon("logo.png"); // crea un objeto ImagenIcono
        frame.setIconImage(imagen.getImage()); // cambia el icono del frame(marco)
        
        frame.getContentPane().setBackground(new Color(0xF15F8F)); 
        /* cambia el color de fondo, de estas maneras 
            Color.green o red, colores simples o 
            new Color(r,g,b) colores rgb o 
            new Color(0xFFFFFF) colores hexadecimales (en este ejemplo blanco)
        */
        
        //new MiFrame();
        
        //si se realizarán modificaciones es necesario ponerle un identificador, 
        //si no puede solo inicializarlo como se muestra aca
        //MiFrame miframe = new MiFrame();
        
    }
    
}
