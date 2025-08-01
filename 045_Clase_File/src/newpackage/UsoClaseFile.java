package newpackage;
import java.io.File;
public class UsoClaseFile {
    public static void main(String[] args) {
        
        File file = new File("D:\\java programacion autoaprendizaje\\45_Clase_File\\src\\secret_message.txt");
        
        // de esta manera se selecciona si el archivo esta fuera de la carpeta "src"
        //File file = new File("D:\\java programacion autoaprendizaje\\45_Clase_File\\src\\secret_message.txt");
        
        // file.exist: bo0le4no true o false si el archivo existe o no
        
        if(file.exists()){
            System.out.println("That file exists! :O!");
            System.out.println(file.getPath()); // obtiene el path que le asignamos
            System.out.println(file.getAbsolutePath()); //obtiene el path absoluto
            System.out.println(file.isFile()); // booleano si es un archivo o no
            //file.delete(); //elimina el documento

        }else{
            System.out.println("That file doesn't exist :(");
        }
    }
    
}
