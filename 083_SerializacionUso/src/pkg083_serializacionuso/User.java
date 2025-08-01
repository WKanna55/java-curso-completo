package pkg083_serializacionuso;
import java.io.*;
public class User implements Serializable {
    
    private static final long serialVersionUID = 123;
	
    String name;
    transient String password; //valores transitorios(transient) son ignorados
   
    public void hello() {
        System.out.println("Welcome "+name);
    }
    
}
