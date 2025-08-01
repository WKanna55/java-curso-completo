package pkg22_java_metodos;
public class JavaMetods {
    public static void main(String[] args) {
        // método = un bloque de código que se ejecuta cada vez que se le llama
		
	int x = 3;
	int y = 4;
		
	int z = add(x,y);

	System.out.println(z);
        
    }
	
    static int add(int x, int y) {
		
	int z = x + y;
	return z;
		
    }
	
}
    
