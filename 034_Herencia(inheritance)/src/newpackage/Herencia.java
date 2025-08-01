package newpackage;
public class Herencia {
    public static void main(String[] args) {
        
        // inheritance = 	the process where one class acquires,
	//					the attributes and methods of another.
        // herencia = el proceso donde una clase adquiere,
        //              los atributos y métodos de otro
        // Se usa el keyword "extends" como se muestra en el ejemplo de las clases
        // "Car" y "Bike" que serian sub clases de la clase "Vehicle" (clase principal)
        
        Car car = new Car();
        
        car.go();
        
        Bike bike = new Bike();
        
        bike.stop();
        
        System.out.println(car.doors);
        System.out.println(bike.pedals);
        
    }
    
}
