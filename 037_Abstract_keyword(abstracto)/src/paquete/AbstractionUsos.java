package paquete;
public class AbstractionUsos {
    public static void main(String[] args) {
        // abstract = Las clases abstractas no se pueden instanciar, pero pueden tener una subclase.
        //            Los métodos abstractos se declaran sin una implementación, esto
        //            indica que cada subclase tiene que implementar obligatoriamente ese metodo.
        // ojo: en si el objetivo de la clase y metodo abstract es agregar una capa de seguridad al programa
        
        //Vehicle vehicle = new Vehicle(); 
		Car car = new Car();
		
		car.go();
        
    }
    
}
