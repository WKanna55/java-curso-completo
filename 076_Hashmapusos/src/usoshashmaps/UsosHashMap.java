package usoshashmaps;
import java.util.HashMap;
public class UsosHashMap {
    public static void main(String[] args) {
        // HashMap implementa la interfaz Map (necesita importar)
        // HashMap es similar a ArrayList, pero con pares clave-valor
        // almacena objetos, necesita usar Wrapper Class(clasees envueltas)
        // ej: (nombre, correo electrónico), (nombre de usuario, ID de usuario), (país, capital)
        
        HashMap<String, String> paises = new HashMap<>();
        
        //agregar una clave y valor (key, value)
        paises.put("Peru", "Lima");
        paises.put("Argentina", "Buenos aires");
        paises.put("Chile", "Santiago");
        paises.put("Colombia", "Bogota");
        
        System.out.println("metodo containsKey: " + paises.containsKey("Peru"));
        
        //System.out.println(paises);
	//paises.remove("Peru");
	//System.out.println(paises.get("Chile"));
	//paises.clear();
	System.out.println("metodo size: " + paises.size());
	paises.replace("Peru", "Arequipa"); // reemplazar un valor a una clave
	System.out.println("metodo containsKey: " + paises.containsKey("Mexico"));
	System.out.println("metodo containsValue: " + paises.containsValue("Lima"));
        
        //iterar un hashmap
        for (String i : paises.keySet()){ // conjunto(set) de claves(key) iterable
            System.out.println(i); //key(clave)
            System.out.println(paises.get(i)); // value(valor)
        }
    }
}
