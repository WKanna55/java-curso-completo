package pkg19_arraylists;

import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
        // ArrayList = una matriz de tamaño variable.
        //             Los elementos se pueden agregar y eliminar después de la 
        //             fase de compilación almacenar tipos de datos de referencia (wrappers classes)
		
        ArrayList<String> food = new ArrayList<String>();
	//ArrayList<String> food = new ArrayList<>(); // diamond inference
		
	food.add("pizza");
	food.add("hamburger");
	food.add("hotdog");
		
	//food.set(0, "sushi");
	//food.remove(2);
	//food.clear();
		
	for(int i=0; i<food.size(); i++) {
            System.out.println(food.get(i));
	}
    }
    
}
