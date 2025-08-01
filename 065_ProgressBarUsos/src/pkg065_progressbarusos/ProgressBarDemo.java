package pkg065_progressbarusos;
import java.awt.*;
import javax.swing.*;
public class ProgressBarDemo {
    JFrame frame = new JFrame();
    JProgressBar bar = new JProgressBar(0,100);
    
    ProgressBarDemo(){
		
        bar.setValue(0);//valor inicial de la barra
	bar.setBounds(0,0,420,50);// posicion y tamaño
	bar.setStringPainted(true);// mostrar texto(numeros) en la barra
	bar.setFont(new Font("MV Boli",Font.BOLD,25));
            //fuente del componente
	bar.setForeground(Color.blue);// color del texto y el llenado
	bar.setBackground(Color.black); // color de la barra
		
	frame.add(bar); // agregar la barra al frame 
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setSize(420, 420);
	frame.setLayout(null);
	frame.setVisible(true);
		
	fill();
    }
    /**
     * Aumentar el progreso de la barra
     */
    public void fill() {
	int counter =0;
	while(counter<=100) {
            bar.setValue(counter);
            try {
		Thread.sleep(50);
                    //hilo que suma cada 50 milisegundos 1 a la barra
            } catch (InterruptedException e) {
		e.printStackTrace();
            }
		counter +=1;
            }
        bar.setString("Done! :)");
    }
}
