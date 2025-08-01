package paquete;
public class UsoDeInterface {
    public static void main(String[] args) {
        
        // interface = una plantilla que puede ser aplicada a una clase
        //             similar a la herencia, pero especifica que contiene / debe hacer la clase 
        //             las clases pueden aplicar mas de una interface, la herencia esta limitada a 1 super
        // suposicion = similar a las clases abstractas, deb en tener el mismo proposito de agregar capas de seguridad
        
        
        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();
        Fish fish = new Fish();
        
        hawk.hunt();
        rabbit.flee();
        
        fish.flee();
        fish.hunt();
        
    }
    
}
