package package2;
import package1.*;
public class C {    //si quitamos public de aca la clase "A" no podra crear objetos "C"
    
    public    String publicMessage = "This is public";
    protected String protectedMessage = "This is protected";
              String defaultMessage = "This is the deafult";
    private   String privateMessage  = "This is private";
    
    /*
    public: visible in all classes in all packages
    protected: visible to all classes in the same package or classes in other packages that are a subclass
    default: visible to all classes in the same package 
    private: visible only in the same class
    */
    /*
    public   : visible en todas las clases en todos los paquetes
    protected: visible para todas las clases en el mismo paquete o clases en otros paquetes que son una subclase
    default(en blanco): visible para todas las clases en el mismo paquete
    private  : visible solo en la misma clase
    */
}
