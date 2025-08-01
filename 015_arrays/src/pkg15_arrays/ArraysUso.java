package pkg15_arrays;
public class ArraysUso {
    public static void main(String[] args) {
        // array = se utiliza para almacenar múltiples valores dentro de una sola variable
        
        String[] food = {"Pizza", "Soup", "Hamburger"};
        System.out.println(food[0] + food[1] + food[2]);
        
        String[] cars = new String[3];
		
	cars[0] = "Camaro";
	cars[1] = "Corvette";
	cars[2] = "Tesla";
	
        // for clasico
        for(int i=0; i<cars.length; i++) {
            System.out.println(cars[i]);
	}
        //for moderno -> tambien llamdo for-each o enhaced for
        //declara variable String "car" e indica que itere ":"  en array "cars"
        for (String car : cars) {
            System.out.println(car);
        }
    }
    
}
