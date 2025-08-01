package pkg18_wrapper_classes;
public class WrapperClasses {
    public static void main(String[] args) {
        //wrapper class = proporciona una forma de usar tipos de datos primitivos como tipos 
        //                  de datos de referencia los tipos de datos de referencia contienen métodos 
        //                  útiles que se pueden usar con colecciones (por ejemplo, ArrayList)
  
        //primitive  // wrapper (envuelto -> referencia)
        //---------  // -------
        // boolean      Boolean
        // char         Character
        // int          Integer
        // double       Double
        // long         Long
        // byte         Byte
        // short        Short
 
        // autoboxing = la conversión automática que hace el compilador de Java entre los 
        //              tipos primitivos y sus correspondientes clases contenedoras de objetos
        // unboxing = lo contrario de autoboxing. Conversión automática de clase contenedora a primitiva
  
        Boolean a = true;
        System.out.println("a = " + a);
        Character b = '@';
        System.out.println("b = " + b);
        Integer c = 123;
        System.out.println("c = " + c);
        Double d = 3.14;
        System.out.println("d = " + d);
        String e = "Bro";
        System.out.println("e = " + e);
        Long f = 1000L;
        System.out.println("f = " + f);
        Byte g = 102;
        System.out.println("g = " + g);
        Short h = 1112;
        System.out.println("h = " + h);
        
    }
    
}
