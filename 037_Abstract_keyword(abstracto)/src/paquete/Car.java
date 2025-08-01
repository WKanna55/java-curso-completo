package paquete;
public class Car extends Vehicle{ // car hereda de vehicle una clase abstracta
    
    @Override       // al "Vehicle" tener un metodo abstracto es obligatorio que se implemente este ultimo en
                    // la subclase, anulando asi el metodo de la clase principal(overriding)
	void go() {
		System.out.println("The driver is driving the car");
		
	}
    
}
