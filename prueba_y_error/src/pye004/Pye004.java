package pye004;
public class Pye004 {
    public static void main(String[] args) {
        String texto = "Hola mundo";
        
        String texto02 = "hola@123";
        
        String texto03 = "ha";
        
        //texto.matches("\\d");
        //texto.matches("\\D\\D\\D");
        //texto.matches("Kanna");
        //texto.matches("[abc]");
        //texto.matches("a?")
        //texto.matches("\\d+")
        //texto.matches("\\d{4}")
        //texto.matches("[\\D*]+@\\d*")
        //texto.matches(".*") // excepto salto de linea "\n"
        //texto.matches("[^0-9]*") // no digitos
        
        //System.out.println(texto.matches("Hola mundo"));
        //System.out.println(texto.equals("Hola mundo"));
        //System.out.println(texto02.matches("[\\w*]+@\\d*"));
        System.out.println(texto03.matches("[ha]"));
    }
    
}
