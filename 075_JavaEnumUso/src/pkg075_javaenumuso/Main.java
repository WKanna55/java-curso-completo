package pkg075_javaenumuso;

enum Planeta{ // lista de plantes constantes
    MERCURIO(1), 
    VENUS(2),
    TIERRA(3),
    MARTE(4),
    JUPITER(5),
    SATURNO(6),
    URANO(7),
    NEPTUNO(8),
    PLUTON(9);
    
    
    int numero;
    private Planeta(int numero) { 
    // constructor para asociar cada planeta con sus valores respectivos
        this.numero = numero;
    }
    
}

public class Main {
    public static void main(String[] args) {
        //enum = enumerado (lista ordenada de elementos en una colección)
        //agrupación de constantes que se comportan de manera similar a los objetos
        
        Planeta miPlaneta = Planeta.MARTE;
        habitable(miPlaneta);
        
    }
    
    static void habitable(Planeta miPlaneta){
        
        switch(miPlaneta){
            
            case TIERRA: 
                System.out.println("Este planeta es habitable");
                System.out.println("Este planeta es el #" + miPlaneta.numero);
                break;
            default:
                System.out.println("Planeta no habitable");
                System.out.println("Este planeta es el #" + miPlaneta.numero);
                break;
        }
    }
}
