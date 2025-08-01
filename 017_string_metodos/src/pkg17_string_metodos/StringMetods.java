package pkg17_string_metodos;
public class StringMetods {
    public static void main(String[] args) {
    // String = un tipo de datos de referencia que puede almacenar uno o más caracteres
    // los tipos de datos de referencia tienen acceso a métodos útiles
  
    String name = "Bro";
  
    //boolean result = name.equalsIgnoreCase("bro");
    //int result = name.length();   // longitud del  texto
    //char result = name.charAt(0);     // Caracter en un indice del texto
    //int result = name.indexOf("o");   // indice de un caracter en  un texto
    //boolean result = name.isEmpty();  // booleano indica si esta vacio o no
    //String result = name.toUpperCase();   // texto a mayusculas
    //String result = name.toLowerCase();   // texto a minusculas
    //String result = name.trim();      // recorta los espacios en blanco
    String result = name.replace('o', 'a'); //reemplaza un caracter en el texto por otro
  
    System.out.println(result);
    }
    
}
