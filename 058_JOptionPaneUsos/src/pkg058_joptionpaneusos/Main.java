package pkg058_joptionpaneusos;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        //JOptionPane = abre un cuadro de diálogo estándar que solicita a los 
        //              usuarios un valor o les informa de algo.
  
        //JOptionPane.showMessageDialog(null, "This is a message dialog box", "title", JOptionPane.PLAIN_MESSAGE);
        //JOptionPane.showMessageDialog(null, "Here is some useless info", "title", JOptionPane.INFORMATION_MESSAGE);
        //JOptionPane.showMessageDialog(null, "really?", "title", JOptionPane.QUESTION_MESSAGE);
        //JOptionPane.showMessageDialog(null, "Your computer has a VIRUS!", "title", JOptionPane.WARNING_MESSAGE);
        //JOptionPane.showMessageDialog(null, "CALL TECH SUPPORT OR ELSE!", "title", JOptionPane.ERROR_MESSAGE);
  
        //int answer = JOptionPane.showConfirmDialog(null, "bro, do you even code?");
        //String name = JOptionPane.showInputDialog("What is your name?: ");
  
        String[] responses = {"No, you are!","thank you!","*blush*"};
        
        int answer = JOptionPane.showOptionDialog(
        null,
        "You are the best! :D", 
        "Secret message", 
        JOptionPane.DEFAULT_OPTION, 
        0, 
        null, 
        responses, 
        responses[0]);
        System.out.println(answer);
  
    }
    
}
