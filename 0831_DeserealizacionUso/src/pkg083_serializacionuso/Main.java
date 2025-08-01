package pkg083_serializacionuso;
import java.io.*;
public class Main {
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        // Deserialización:
        // El proceso inverso de convertir un flujo de bytes en un objeto.
        // (Piense en esto como si estuviera cargando un archivo guardado)
	   
	// Pasos para deserializar
	// ---------------------------------------------------------------
	// 1. Su clase debe implementar una interfaz Serializable
	// 2. 2. agregar import java.io.Serializable;
	// 3. FileInputStream fileIn = new FileInputStream(file path);
	// 4. ObjectInputStream in = new ObjectInputStream(fileIn);
	// 5. objectNam = (Class) in.readObject();
	// 6. in.close(); fileIn.close();
	// ---------------------------------------------------------------
        
        // Notas importantes:
        // 1. Las clases secundarias de una clase principal que implementa Serializable también lo harán
        // 2. Los campos estáticos no se serializan (pertenecen a la clase, no a un objeto individual)
	// 3. 3. Los campos declarados como "transitorios"("transient") no se serializan, se ignoran
	// 4. la definición de la clase ("archivo de clase")("class file") en sí misma no se registra, 
        //      cámbiela(cast) como el tipo de objeto
	// 5. serialVersionUID es un ID de versión único
	
	// SerialVersionUID:
        // serialVersionUID es un ID único que funciona como una versión #
	// verifica que el remitente y el receptor de un objeto serializado,
	// tener clases cargadas para ese objeto que son compatibles
	// Asegura que el objeto sea compatible entre máquinas
	// El número debe coincidir. de lo contrario, esto causará una InvalidClassException
	// Se calculará un SerialVersionUID en función de las propiedades de la clase, los miembros, etc.
	// Una clase serializable puede declarar su propio serialVersionUID explícitamente (recomendado)
        
        // ojo: el paquete tiene que tener el mismo nombre o la misma ruta del paquete con la clase del objeto serializado
        
        User user = null;
        
        FileInputStream fileIn;
        
        fileIn = new FileInputStream("D:\\Programacion\\java programacion autoaprendizaje\\083_SerializacionUso\\empleado.ser");
	ObjectInputStream in = new ObjectInputStream(fileIn);
	user = (User) in.readObject();
	in.close();
	fileIn.close();
        
        long serialVersionUID = ObjectStreamClass.lookup(user.getClass()).getSerialVersionUID();
	System.out.println("serialVersionUID: "+serialVersionUID);
        
        System.out.println("name: " + user.name);
        System.out.println("password: " + user.password);

        user.hello();
        
    }
    
}
