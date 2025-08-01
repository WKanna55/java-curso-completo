package newpackage;
public class PolimorfismoUso {
    public static void main(String[] args) {
        // polimorfismo = palabra griega para poli-"muchos", morph-"forma"
        //                La capacidad de un objeto para identificarse como más de un tipo
        // supose: Cada objeto puede ejecutar un metodo de diferente forma, ver Overriding o anulacion de metodos
        
        Car car = new Car();
        Bicycle bicycle = new Bicycle();
        Boat boat = new Boat();
        
        Vehicle[] racers = {car, bicycle, boat};
            // se puede crear un array de una clase padre que contiene clases hijas
        
        //car.go();
        //bicycle.go();
        //boat.go();
        
        for (Vehicle x : racers){
            x.go();
        }
        
    }
    
}
