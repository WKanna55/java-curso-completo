package pye002;
public class Pye002 {
    public static void main(String[] args) {
        
        switch (Dias.MIÉRCOLES) {
            case LUNES:
            case VIERNES:
                System.out.println("Es día laboral");
                break;
            case SÁBADO:
            case DOMINGO:
                System.out.println("Es fin de semana");
                break;
            default:
                System.out.println("Es otro día de la semana");
                break;
        }
    }

}
    
