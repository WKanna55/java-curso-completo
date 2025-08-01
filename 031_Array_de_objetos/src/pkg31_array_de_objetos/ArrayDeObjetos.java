package pkg31_array_de_objetos;
public class ArrayDeObjetos {
    public static void main(String[] args) {
        
        //Food[] refrigerator = new Food[3]; // primera fora de declarar array de objetos
        
        Food food1 = new Food("Pizza");
        Food food2 = new Food("Hamburger");
        Food food3 = new Food("Hotdog");
        
        Food[] refrigerator = {food1, food2, food3};
        
        //refrigerator[0] = food1;          //arriba
        //refrigerator[1] = food2;          //arriba
        //refrigerator[2] = food3;          //arriba
        
        System.out.println(refrigerator[0].name);
	System.out.println(refrigerator[1].name);
	System.out.println(refrigerator[2].name);
        
    }
    
}
