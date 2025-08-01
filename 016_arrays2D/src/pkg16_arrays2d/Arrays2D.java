package pkg16_arrays2d;
public class Arrays2D {
    public static void main(String[] args) {
        // 2D array = una matriz(arreglo) de matrices(arreglos)
		
	String[][] cars = {	
                            {"Camaro","Corvette","Silverado"},
                            {"Mustang","Ranger","F-150"},
                            {"Ferrari","Lambo","Tesla"}
                          };
		
        /*
        String[][] cars = new String[3][3];
        cars[0][0] = "Camaro";
        cars[0][1] = "Corvette";
        cars[0][2] = "Silverado";
        cars[1][0] = "Mustang";
        cars[1][1] = "Ranger";
        cars[1][2] = "F-150";
        cars[2][0] = "Ferrari";
        cars[2][1] = "Lambo";
        cars[2][2] = "Tesla";
         */
        //-----------------------------------------------------------------
        // for clasico iteracion anidada
        for(int i=0; i<cars.length; i++) {
            System.out.println();
            for(int j=0; j<cars[i].length; j++) {
		System.out.print(cars[i][j]+" ");
            }
	}
        //-----------------------------------------------------------------
        // for moderno (enhaced for o each-for) iteracion anidada
        for (String[] car : cars) {
            System.out.println();
            for (String car1 : car) {
                System.out.print(car1 + " ");
            }
        }
    }
    
}
