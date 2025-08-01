package pkg082_genericosusos;
public class EjemploMetodosGenericos {
    public static void main(String[] args) {
        /*
        * genéricos = permite que los tipos (clases e interfaces) sean parámetros al definir:
        *             clases, interfaces y métodos
        *             un beneficio es eliminar la necesidad de crear múltiples versiones
        *             de métodos o clases para varios tipos de datos.
        *             Usar 1 versión para todos los tipos de datos de referencia(no primitivos)
        */
        
        Integer[] intArray = {1, 2, 3, 4, 5};
        Double[] doubleArray = {5.5, 4.4, 3.3, 2.2, 1.1};
        Character[] charArray = {'H', 'E', 'L', 'L', 'O'};
        String[] stringArray = {"B","Y","E"};
      
        System.out.print("Integer Array: ");
        displayArray(intArray);
        System.out.println(firstIndex(intArray));

        System.out.print("Double Array: ");
        displayArray(doubleArray);
        System.out.println(firstIndex(doubleArray));

        System.out.print("Character Array: ");
        displayArray(charArray);
        System.out.println(firstIndex(charArray));
      
        System.out.print("String Array: ");
        displayArray(stringArray);
        System.out.println(firstIndex(charArray));
      
    }
    
    // metodo generico
    //            <T> *buenas practica      T[]
    public static <Thing> void displayArray(Thing[] array) {

        for(Thing x : array) {
            System.out.print(x+" ");
        }
        System.out.println();
    }
  
    // metodo generico con retorno generico 
    public static <Thing> Thing firstIndex(Thing[] array) {
	return array[0];
    }
    
}
