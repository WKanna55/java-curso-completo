package pkg083_serializacionuso;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;

public class Main {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        // Serialización:
        // El proceso de convertir un objeto en un flujo de bytes(byte stream).
	// Persiste (guarda el estado) el objeto después de que el programa sale
	// Este flujo de bytes puede guardarse como un archivo o enviarse a través de una red
	// El flujo de bytes se puede guardar como un archivo (.ser) que es independiente de la plataforma
	// (Piense en esto como si estuviera guardando un archivo con la información del objeto)
	
	// Pasos para serializar
	// ---------------------------------------------------------------
	// 1. Su clase debe implementar una interfaz Serializable
	// 2. agregar -> import java.io.Serializable;
	// 3. FileOutputStream fileOut = new FileOutputStream(file path);
	// 4. ObjectOutputStream out = new ObjectOutputStream(fileOut);
	// 5. out.writeObject(objectName)
	// 6. out.close(); fileOut.close();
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
        
        User user = new User();
      
        user.name = "Kanna";
        user.password = "RenaFuwa";
        
        FileOutputStream fileOut = new FileOutputStream("empleado.ser");
        ObjectOutputStream out = new ObjectOutputStream(fileOut);
        out.writeObject(user);
        out.close();
        fileOut.close();
        System.out.println("Objeto guardado!");
        
        long serialVersionUID = ObjectStreamClass.lookup(user.getClass()).getSerialVersionUID();
        System.out.println("serialVersionUID: "+serialVersionUID);
        
    }
    
}
