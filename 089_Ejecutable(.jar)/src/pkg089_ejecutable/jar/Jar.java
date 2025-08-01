package pkg089_ejecutable.jar;
import java.awt.*;
import javax.swing.*;
public class Jar {
    public static void main(String[] args) {
        
        /*
        Cree un jar ejecutable con Eclipse IDE
        -----------------------------------------
        1. Haga clic derecho en el proyecto Java (elija un proyecto con una GUI)
        2. Exportar
        3. Java, archivo Jar ejecutable
        4. En Configuración de lanzamiento, seleccione su proyecto
        5. En Destino de exportación, seleccione dónde desea que se exporte este archivo jar
        6. Finalizar

        Crea un jar ejecutable con IntelliJ
        -----------------------------------------
        1. Archivo, estructura del proyecto, artefactos, (+), JAR, jar del módulo con dependencias
        2. Clase principal: seleccione la clase que contiene su método principal
        3. Bien
        3. Cambie el directorio de salida al lugar donde desea que se guarde este JAR
        6. Aplicar, Aceptar
        7. Construir (parte superior de la ventana en IntelliJ), Construir artefactos, Construir

        Si desea un icono, convierta una imagen en un archivo .ico
        ----------------------------------------------------
        1. https://icoconvert.com/ (este es un sitio decente)
        2. Elija su imagen (tipo de archivo mi variedad)
        3. Subir
        4. Convertir a ICO
        5. Descarga tu icono

        Utilice Launch4j para crear un .exe con un icono personalizado
        ----------------------------------------------
        1. Instale Launch4j http://launch4j.sourceforge.net/
        2. Archivo de salida: busque el destino de salida y asigne un nombre a su archivo que termine con .exe
        3. Jar: busque dónde guardó su jar o el archivo jar ejecutable
        4. Ícono (opcional): busque su ícono personalizado (debe ser .ico)
        5. navegue a la pestaña JRE
        6. Ruta JRE incluida: Busque la ubicación de su jdk (Ejemplo C:\Program Files\Java\jdk-14.0.1)
        7. En la parte superior de la ventana, haga clic en Build Wrapper (icono de engranaje)
        8. nombre y guarde el archivo de configuración de Lauch4j donde desee
        9. Su application.exe debe guardarse en la ubicación de su archivo de salida (ya no necesita archivos anteriores)
        */
        
        JFrame frame = new JFrame();
        frame.setSize(420,420);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        JLabel label = new JLabel();
        label.setBounds(50,50,300,300);
        label.setOpaque(true);
        label.setBackground(Color.red);
        frame.add(label);
    }
    
}
