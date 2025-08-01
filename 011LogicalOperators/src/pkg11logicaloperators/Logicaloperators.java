package pkg11logicaloperators;
import java.util.Scanner;
public class Logicaloperators {
    public static void main(String[] args) {
        
	// operadores lógicos = utilizados para conectar dos o más expresiones
	//
	// && = (Y) ambas condiciones deben ser verdaderas
	// || = (O) cualquier condición debe ser verdadera
	// !  = (NO) invierte el valor booleano de la condición

        // ---------------------------- Example 1 -----------------------------

	int temp = 15;
		
	if(temp>30) {
		System.out.println("It is hot outside");
	}
	else if(temp>=20 && temp<=30) {
		System.out.println("It is warm outside");
	}
	else {
		System.out.println("It is cold outside");
	}


        // ---------------------------- Example 2 -----------------------------

	Scanner scanner = new Scanner(System.in);
		
	System.out.println("You are playing a game! Press q or Q to quit");
	String response = scanner.next();
		
	if(!response.equals("q") && !response.equals("Q")) {
		System.out.println("YOu are still playing the game *pew pew*");
	}
	else {
		System.out.println("You quit the game");
	}
    }
    
}
