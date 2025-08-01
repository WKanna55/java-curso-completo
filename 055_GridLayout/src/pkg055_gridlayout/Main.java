package pkg055_gridlayout;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        // Administrador de diseño = Define el diseño natural de los componentes dentro de un contenedor
		
	// GridLayout = coloca los componentes en una cuadrícula de celdas.
	//		Cada componente ocupa todo el espacio disponible dentro de su celda,
	//		y cada celda tiene el mismo tamaño.

	JFrame frame = new JFrame();
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setSize(500, 500);
	frame.setLayout(new GridLayout(3,3,0,0));
		
	frame.add(new JButton("1"));
	frame.add(new JButton("2"));
	frame.add(new JButton("3"));
	frame.add(new JButton("4"));
	frame.add(new JButton("5"));
	frame.add(new JButton("6"));
	frame.add(new JButton("7"));
	frame.add(new JButton("8"));
	frame.add(new JButton("9"));
		
	frame.setVisible(true);
        
    }
    
}
