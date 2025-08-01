package pkg28_java_variable_scope;
import java.util.Random;
public class DiceRoller { //dos maneras de escribr el programa
    
    //declarando variables globales, es decir que se puede ver en toda la clase
    Random random;
    int number;
    
    DiceRoller(){
        random = new Random();
        roll();
    }
    
    void roll(){
        number = random.nextInt(6)+1;
        System.out.println(number);
    }
    
}

/*
//declarando variables locales, es decir solo son visibles para el metodo (constructor en este caso)
// entonces para que los vea el metodo "roll" tenermos que pasar estas variables como argumentos
DiceRoller(){
        Random random = new Random();
        int number = 0;
        roll(random, number);
    }
    
    void roll(Random random, int number){
        number = random.nextInt(6)+1;
        System.out.println(number);
    }
*/