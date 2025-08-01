package pkg082_genericosusos;
public class EjemploClasesGenericas {
    public static void main(String[] args) {
        // ejemplos: ArrayList es una clase generica con un parametro,
        // HashMap es una clase generica con 2 parametros
        
        //tipos acotados (bounded types )= puede crear los objetos de una clase 
	//     genérica para tener datos de tipos derivados específicos ejm. Number
	   
	MyGenericClass<Integer,Integer> myInt = new MyGenericClass<>(1,9);
	MyGenericClass<Double,Double> myDouble = new MyGenericClass<>(3.14,1.01);   
	//MyGenericClass<Character,Character> myChar = new MyGenericClass<>('@','$');
	//MyGenericClass<String,Character> myString = new MyGenericClass<>("Hello",'!');
	  
	   	   
	System.out.println(myInt.getValue());
	System.out.println(myDouble.getValue());
	//System.out.println(myChar.getValue());
	//System.out.println(myString.getValue());
        
    }
    
}
