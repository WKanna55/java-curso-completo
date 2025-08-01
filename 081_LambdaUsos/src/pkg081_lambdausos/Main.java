package pkg081_lambdausos;
import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        /* expresión lambda = función para Java 8 y superior
        * también conocido como método anónimo
        * una forma más corta de escribir clases anónimas con un solo método
        *
        * necesita usar una interfaz funcional o usar una interfaz funcional predefinida
        * estas contienen solo un método abstracto
        * ex. ActionListener, Runnable, (definido por el usuario)
        *
        * Se puede usar una expresión Lambda en cualquier lugar donde se requiera una interfaz funcional
        * Cómo usar una expresión lambda:
        * (argumentos) -> {accion/es}
        */

        /* 
        --------------------- ejemplo 1 ---------------------(inicio)
        */
	String name = "Bro";
	char symbol = '!';
	
	MyInterface myInterface = (x,y) -> {
            System.out.println("Heello World!");
            System.out.println("It is a nice day "+x+y);
	};
			
	MyInterface myInterface2 = (x,y) -> {
		System.out.println("Hello "+x+y);
	};
			
	myInterface.mensaje(name,symbol);
	myInterface2.mensaje(name,symbol);
        /* 
        --------------------- ejemplo 1 ---------------------(fin)
        */
        
        
        /* 
        --------------------- ejemplo 2 ---------------------(inicio)
        */
        
        JFrame frame = new JFrame();
        frame.setSize(500,500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        JButton boton1 = new JButton("BOTON 1");
        boton1.setBounds(100, 100, 200, 100);
        boton1.addActionListener(
            (e) -> System.out.println("presionaste el boton 1")
        );
        
        JButton boton2 = new JButton("BOTON 2");
        boton2.setBounds(100, 200, 200, 100);
        boton2.addActionListener(
            (e) -> System.out.println("presionaste el boton 2")
        );
        
        
        frame.add(boton1);
        frame.add(boton2);
        
        /* 
        --------------------- ejemplo 2 ---------------------(fin)
        */
    }
}
