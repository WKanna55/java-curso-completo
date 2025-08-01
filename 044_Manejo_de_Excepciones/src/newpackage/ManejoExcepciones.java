package newpackage;
import java.util.Scanner;
import java.util.InputMismatchException;
public class ManejoExcepciones {
    public static void main(String[] args) {
        // exception = 	an event that occurs during the execution of a program that,
	//		disrupts the normal flow of instructions
        // excepción =  un evento que ocurre durante la ejecución de un programa que,
        //              interrumpe el flujo normal de instrucciones
		
	Scanner entrada = new Scanner(System.in);
        
        // bloque try:  En este bloque ejecutamos codigo que pueda tener muchos errores
        // para asi manejarlos apropiadamente y no interrumpir el programa
	try {
            System.out.println("Enter a whole number to divide: ");
            int x = entrada.nextInt();
		
            System.out.println("Enter a whole number to divide by: ");
            int y = entrada.nextInt();
            
            int z = x/y;
            
            System.out.println("result: " + z);
	}
        
        //bloque catch: captura una excepcion especifica o general y ejecuta el codigo que contiene
        //segun el error que se encuentre, o si no el general si no especificamos correctamente
        //es  buena practica especificar todos los errores que se puedan
	catch(ArithmeticException e) {
            System.out.println("You can't divide by zero! IDIOT!");
	}
	catch(InputMismatchException e) {
            System.out.println("PLEASE ENTER A NUMBER OMFG!!!");
        }
	catch(Exception e) {
            System.out.println("Something went wrong");
	}
        
        // finally siempre se ejecutará no importa que
        // es buena practica cerrar archivos objetos etc que se esten ejecutando en segundo plano
	finally {
            entrada.close();
        }
        
    }
}
