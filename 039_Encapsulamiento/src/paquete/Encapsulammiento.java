package paquete;
public class Encapsulammiento {
    public static void main(String[] args) {
        
        // Encapsulation = attributes of a class will be hidden or private, 
	//Can be accessed only through methods (getters & setters)
	//You should make attributes private if you don't have a reason to make them public/protected
        
        //Encapsulación = los atributos de una clase serán ocultos o privados,
        //Solo se puede acceder a través de métodos (getters & setters)
        //Deberías hacer que los atributos sean privados si no tienes una razón para hacerlos públicos/protegidos
        
        Car car = new Car("Chevrolet","Camaro",2021);
        
        System.out.println(car.getMake());
        System.out.println(car.getModel());
        System.out.println(car.getYear());
        
        car.setYear(2023);  //cambiar un valor privado
        
        System.out.println(car.getMake());
        System.out.println(car.getModel());
        System.out.println(car.getYear());
        
    }
    
}
