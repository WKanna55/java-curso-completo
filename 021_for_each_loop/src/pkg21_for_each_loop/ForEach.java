package pkg21_for_each_loop;
import java.util.ArrayList;
public class ForEach {
    public static void main(String[] args) {
        // for-each = 	técnica de recorrido para iterar a través de los elementos 
	//		en una matriz/colección; menos pasos, más legible;
	//		menos flexible
		
	//String[] animals = {"cat","dog","rat","bird"};
	ArrayList<String> animals = new ArrayList<String>();
		
	animals.add("cat");
	animals.add("dog");
	animals.add("rat");
	animals.add("bird");
		
	for(String i : animals) {
            System.out.println(i);
	}
        
    }
    
}
