package newpackage;
public class MethodOverriding {
    public static void main(String[] args) {
        // anulación del método = Declarar un método en la subclase,
        //                        que ya está presente en la clase principal.
        //                        hecho para que una clase secundaria pueda dar su propia implementación
        // ojo: buena practica usar una anotacion "@Override" al metodo que anula el metodo de su clase principal
        
        // la clase "Dog" hereda de la clase principal "Animal", instanciamos y ponemos el  metodo
        // "speak" de la clase animal a prueba en la clase dog, pero este metodo aplicado en la clase Dog
        // no muestra el metodo de la clase Animal sino que uno mas especifico, esto gracaias a que anulamos el metodo
        // de la clase animal. mirar el ejemplo
        
        Dog dog = new Dog();
        
        dog.speak();  
        
        Animal animal = new Animal();
        
        animal.speak();
    }
    
}
