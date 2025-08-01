package error_de_scanner;
import java.util.Scanner;
public class Error_de_scanner {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Nombre: ");
        String nombre = entrada.nextLine();
        System.out.println("Edad: ");
        int edad = entrada.nextInt();
        System.out.println("comida: ");
        String comida = entrada.nextLine();
        
        System.out.println("nombre es "+nombre);
        System.out.println("Edad es "+edad);
        System.out.println("comida favorita es "+comida);
    }
    
}
