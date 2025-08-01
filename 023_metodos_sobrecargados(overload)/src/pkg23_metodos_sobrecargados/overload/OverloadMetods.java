package pkg23_metodos_sobrecargados.overload;
public class OverloadMetods {
    public static void main(String[] args) {
        //métodos sobrecargados = métodos que comparten el mismo nombre pero tienen diferentes parámetros
        //                        nombre del método + parámetros = firma del método
		
	double x = add(1.0,2.0,3.0,4.0);
		
	System.out.println(x);
    }
    
    static int add(int a, int b) {
	System.out.println("This is overloaded method #1");
	return a + b;
    }
    static int add(int a, int b, int c) {
	System.out.println("This is overloaded method #2");
	return a + b + c;
    }
    static int add(int a, int b, int c, int d) {
	System.out.println("This is overloaded method #3");
	return a + b + c + d;
    }
    static double add(double a, double b) {
	System.out.println("This is overloaded method #4");
	return a + b;
    }
    static double add(double a, double b, double c) {
	System.out.println("This is overloaded method #5");
	return a + b + c;
    }
    static double add(double a, double b, double c, double d) {
	System.out.println("This is overloaded method #6");
	return a + b + c + d;
    }
    
}
