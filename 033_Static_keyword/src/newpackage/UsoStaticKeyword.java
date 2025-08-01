package newpackage;
public class UsoStaticKeyword {
    public static void main(String[] args) {
        // static = modificador. Se crea y comparte una sola copia de una variable/método.
        //          La clase "posee" el miembro estático
        // para acceder al metodo o atributo usar el "nombredelaclase."
        
        Food food1 = new Food("Pizza");
        Food food2 = new Food("Hamburger");
        Food food3 = new Food("Hotdog");
        Food food4 = new Food("Soup");
        
        System.out.println(Food.amountOfFood);
        System.out.println();
        Food.DisplayFoodAmount();
    }
    
}
