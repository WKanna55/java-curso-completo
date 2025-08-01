package pkg07.math.pkgclass;
import java.util.Scanner;
public class MathClass {
    public static void main(String[] args) {
        double x = 3.14, y=5.212 , z = 15.855;
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("max de x e y: " + Math.max(x, y));
        System.out.println("max de x e y: " + Math.min(x, y));
        System.out.println("round: " + Math.round(x));
        System.out.println("ceil: " + Math.ceil(y));
        System.out.println("floor: " + Math.floor(z));
        
        System.out.println("lado x: ");
        x = entrada.nextDouble();
        System.out.println("lado y: ");
        y = entrada.nextDouble();
        
        z = Math.sqrt((x*x)+(y*y));
        System.out.println("hipotenusa es: "+z);
        entrada.close();
    }
    
}
