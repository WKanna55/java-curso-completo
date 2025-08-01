package pkg08_random_class;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random aletorio = new Random();
        int x = aletorio.nextInt(6)+1; //lados de un dado del 1 a 6 aletorio
        System.out.println(x);
        double y  = aletorio.nextDouble();
        System.out.println(y);
        boolean z = aletorio.nextBoolean();
        System.out.println(z);
    }
    
}
