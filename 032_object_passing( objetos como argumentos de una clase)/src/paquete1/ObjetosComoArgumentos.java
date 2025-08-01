package paquete1;
public class ObjetosComoArgumentos {
    public static void main(String[] args) {
        
        Car carro1 = new Car("Corvette");
        Car carro2 = new Car("Tesla");
        
        Garage garaje = new Garage();
        
        garaje.park(carro1);
        garaje.park(carro2);
    }
    
}
