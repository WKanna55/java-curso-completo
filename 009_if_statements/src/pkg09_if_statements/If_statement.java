package pkg09_if_statements;
public class If_statement {
    public static void main(String[] args) {
    // if declaración = realiza un bloque de código si su condición se evalúa como verdadera
		
	int age = 75;
		//si ponemos age>=18 se ejecutara es porcion de codigo aunque quisieramos el resultado
                //de age == 75, osea el orden importa porque ni bien cumpla esa condicion se ejecuta ese bloque
                //de codigo  y deja el resto sin evaluar
	if(age==75) {   
            System.out.println("Ok Boomer!");
	}
	else if(age>=18) {
            System.out.println("You are an adult!");
	}
	else if(age>=13) {
            System.out.println("You are a teenager!");
	}
	else {
            System.out.println("You are not an adult!");
	}
    }
    
}
