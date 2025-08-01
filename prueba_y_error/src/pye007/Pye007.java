package pye007;
import java.util.UUID;
public class Pye007 {
    public static void main(String[] args) {
        String convert = "c81d4e2e-bcf2-11e6-869b-7df92533d2db";
        UUID identificador = UUID.fromString(convert);
        
        System.out.println(identificador.clockSequence());
        
        /*
        UUID uuid = UUID.randomUUID();
        
        // Obtener la representación en cadena del identificador único
        String uuidString = uuid.toString();
        
        // Dar formato personalizado al identificador único
        String formattedUUID = uuidString.replace("-", "").toUpperCase();
        
        // Imprimir el identificador único con formato personalizado
        System.out.println("Identificador único con formato: " + formattedUUID);
    
        */
        
        /*
        UUID uuid = UUID.randomUUID();
        
        // Obtener la representación en cadena del identificador único
        String uuidString = uuid.toString();
        
        // Imprimir el identificador único generado
        System.out.println("Identificador único: " + uuidString);
        */
        
    }
    
}
