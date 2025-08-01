package pkg48_audio;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.*;

public class AudioUsos {
    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        
        Scanner entrada = new Scanner(System.in);
        
        File archivo = new File("music_random.wav");
        // file para 
        AudioInputStream audioFlujo = AudioSystem.getAudioInputStream(archivo);
        //se utiliza para representar un flujo de audio.
        Clip clip = AudioSystem.getClip();
        //se utiliza para reproducir clips de audio en formato WAV
        clip.open(audioFlujo);

        
        String textomantener = "0";
        
        while(!textomantener.equals("Q")){
            System.out.println("p = iniciar - s = parar - r = reiniciar - q = cerrar");
            System.out.print("Elije: ");
            textomantener = entrada.next();
            textomantener = textomantener.toUpperCase();
            switch(textomantener){
                case "P"-> clip.start();
                case "S"-> clip.stop();
                case "R"-> clip.setMicrosecondPosition(0);
                case "Q"-> clip.close();
                default -> System.out.println("opcion incorrecta");
            }
        }
        
        System.out.println("Programa cerrado");
        
    }
    
}
