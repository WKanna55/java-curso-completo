package pye005;
public class Pye005 {
    public static void main(String[] args) {
         String cadena="Solo se que no se nada";
 
        // ejemplo1: devolvera false, ya que la cadena tiene mas caracteres
        System.out.println("ejemplo1: "+cadena.matches("Solo"));
        
        // ejemplo2: devolvera true, siempre y cuando no cambiemos la cadena Solo
        System.out.println("ejemplo2: "+cadena.matches("Solo.*"));
        
        // ejemplo3: devolvera true, siempre que uno de los caracteres se cumpla
        System.out.println("ejemplo3: "+cadena.matches(".*[qnd].*"));
        
        // ejemplo3: devolvera false, ya que ninguno de esos caracteres estan
        System.out.println("ejemplo4: "+cadena.matches(".*[xyz].*"));
    }
    
}
