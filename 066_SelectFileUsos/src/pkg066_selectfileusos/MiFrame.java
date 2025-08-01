package pkg066_selectfileusos;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.io.File;
public class MiFrame extends JFrame implements ActionListener{

    JButton boton;
    
    public MiFrame(){
        
        boton = new JButton("Presioname");
        boton.addActionListener(this);
        
        this.setSize(500,300);
        this.setPreferredSize(new Dimension(500,300));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setVisible(true);
        this.add(boton);
        this.pack();
        
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == boton){
            JFileChooser fileChooser = new JFileChooser();
            int response = fileChooser.showOpenDialog(null); 
                //selecciona un archivo a abrir
            //int response = fileChooser.showSaveDialog(null); 
                //selecciona un archivo para guardar
            fileChooser.setCurrentDirectory(new File(".")); 
                //establece el path actual(seleccionado)
            if(response == JFileChooser.APPROVE_OPTION) {
		File file = new File(fileChooser.getSelectedFile().getAbsolutePath());
		System.out.println(file);
            }
        }
    }
    
}
