package pkg074_cadenasdemetodos;
public class Main {
    public static void main(String[] args) {
        // method chaining = una sintaxis común para invocar múltiples llamadas 
	//	a métodos en poo, condensar el código en menos líneas
	
	String name = "      bro";
	
	//name = name.concat(" code   ");
	//name = name.toUpperCase();
	//name = name.trim();
	
	name = name.concat("code").toUpperCase().trim();
	
	System.out.println(name);
    }
    
}
