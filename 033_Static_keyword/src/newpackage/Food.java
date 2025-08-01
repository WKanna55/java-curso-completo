package newpackage;
public class Food {
    
    String name;
    static int amountOfFood;
    
    Food(String name){
        this.name = name;
        amountOfFood ++;
    }
    
    static void DisplayFoodAmount(){
        System.out.println("You have " + amountOfFood + " foods.");
    }
    
}
