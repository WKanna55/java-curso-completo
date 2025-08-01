package newpackage;
import java.util.Scanner;
public class UsoDynamicPolymorphism {
    public static void main(String[] args) {
        
        // polimorfismo = muchas formas externas / formas internas
        // dinamico = despues de la compilacion (durante el tiempo de ejecución)
        
        Scanner entrada = new Scanner(System.in);
        Animal animal;  // aca podemos ver como se declara un obejto "Animal" pero sin inicializarlo
                        // pues como no sabemos que obejto será (perro o gato) 
        
        System.out.println("What animal do you want?");
        System.out.print("(1=dog) or (2=cat): ");
        int eleccion = entrada.nextInt();
        
        // este if statement asignara que objeto es nuestra variable animal(en minusculas)
        if (eleccion == 1){
            animal = new Dog();
            animal.speak();
        }
        else if (eleccion == 2){
            animal = new Cat();
            animal.speak();
        } else {
            animal = new Animal();
            System.out.println("That choice was invalid");
            animal.speak();
        }
    }
    
}
