package pkg077_customexceptions;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        int edad = entrada.nextInt();
        try {
            CheckEdad(edad);
        } catch (Exception e) {
            System.err.println("Ocurrio un problema: " + e);
        }
    }
    static void CheckEdad(int edadComprobar) throws EdadException{
        if (edadComprobar < 18) {
            throw new EdadException("\nTienes que ser mayor de edad de 18");
        } else {
            System.out.println("Bienvenido usuario!");
        }
    }
}
