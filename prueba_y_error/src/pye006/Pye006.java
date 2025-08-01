package pye006;

import javax.swing.JOptionPane;

public class Pye006 {
    public static void main(String[] args) {
         String email;
        boolean emailCorrecto;
        do{
            email=JOptionPane.showInputDialog("Introduce un email");
            emailCorrecto=email.matches("[-\\w\\.]+@\\w+\\.\\w+");
        }while(!emailCorrecto);
 
        System.out.println("El email "+email+" es correcto");
        
    }
    
}
