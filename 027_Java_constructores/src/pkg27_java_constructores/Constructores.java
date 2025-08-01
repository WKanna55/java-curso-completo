package pkg27_java_constructores;
public class Constructores {
    public static void main(String[] args) {
        
        Human human1 = new Human("Rick",65,70);
        Human human2 = new Human ("Morty", 16, 50);
        
        // y con ello comprobamos que insta nciamos 2 objetos con atributos diferentes
        System.out.println(human1.name);
        System.out.println(human2.name);
        
        human2.eat();
        human1.drink();
        
    }
    
}
