package pkg12_while_loop;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        // while loop = ejecuta un bloque de código mientras su condición se mantenga verdadera
        // do while = ejecuta un bloque de código mínimo una vez

	Scanner scanner = new Scanner(System.in);
	String name = "";
		
	while(name.isBlank()) {
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
	}
	System.out.println("Welcome "+name);
    }
    
}
