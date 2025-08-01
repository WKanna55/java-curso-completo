package pkg20_arraylists2d;

//import java.util.ArrayList;
import java.util.*;

public class ArraysList2D {
    public static void main(String[] args) {
        //listas manipulables que contienen listas manipulables
        
        ArrayList<ArrayList<String>> groceryList = new ArrayList();
		
	ArrayList<String> bakeryList = new ArrayList();
	bakeryList.add("pasta");
	bakeryList.add("garlic bread");
	bakeryList.add("donuts");
		
	ArrayList<String> produceList = new ArrayList();
	produceList.add("tomatoes");
	produceList.add("zucchini");
	produceList.add("peppers");
		
	ArrayList<String> drinksList = new ArrayList();
	drinksList.add("soda");
	drinksList.add("coffee");
		
	groceryList.add(bakeryList);
	groceryList.add(produceList);
	groceryList.add(drinksList);
	
        System.out.println(produceList);
        System.out.println(produceList.get(1));
	System.out.println(groceryList);
        System.out.println(groceryList.get(0));
        System.out.println(groceryList.get(0).get(2));
    }
    
}
