package pkg46_filewriter;

import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        
        try { // se agrega obligatoriamente el bloque try (intentar)
            FileWriter escritor = new FileWriter("poema.txt");
            // tambien se puede inicializar con un path
            
            escritor.write("Roses are red \nViolets are blue");
            // .write escribe una cadena de texto en un archivo, si no esta 
            // creado el archivo lo crea.
            escritor.append("\n(agregando más poemas)");
            // .append añade testo a al archivo mencionado
            escritor.close();
            //buena practica siempre cerrar el objeto escritor (writer)
            
        } catch (IOException e){ // igualmente obligatoriio el bloque cath(atrapar)
                                // para capturar excepciones y que no se cierre
                                // el programa
            e.printStackTrace();
        }
        
    }
    
}
