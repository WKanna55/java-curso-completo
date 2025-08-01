package pkg47_filereaderusos;

import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        
        //FileReader = lee el contenido de un archivo como un flujo de caracteres. 
        //read() devuelve un valor int que contiene el valor del byte
        //cuando read() devuelve -1, no hay más datos para leer
        
        try{
            FileReader lectura = new FileReader("arte.txt");
            int datos = lectura.read(); 
            while(datos != -1){
                System.out.print((char)datos); 
                // (char)datos->convierte los numeros a caracteres
                datos = lectura.read();
                // leer el siguiente valor numerico
            }
            System.out.println();
            lectura.close();
            
        } catch(IOException e){
            e.printStackTrace();
        }
        
    }
    
}
