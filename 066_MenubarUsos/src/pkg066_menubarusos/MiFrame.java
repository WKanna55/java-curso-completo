package pkg066_menubarusos;
import java.awt.FlowLayout;
import java.awt.event.*;
import javax.swing.*;
public class MiFrame extends JFrame implements ActionListener {

    JMenuBar menuBar;
    JMenu fileMenu;
    JMenu editMenu;
    JMenu helpMenu;
    JMenuItem loadItem;
    JMenuItem saveItem;
    JMenuItem exitItem;
    //ImageIcon loadIcon;
    //ImageIcon saveIcon;
    //ImageIcon exitIcon;
    
    MiFrame(){		
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setSize(300,100);
	this.setLayout(new FlowLayout());
		
	//loadIcon = new ImageIcon("load.png");
	//saveIcon = new ImageIcon("save.png");
	//exitIcon = new ImageIcon("exit.png");
		
	menuBar = new JMenuBar(); // barra de menu
		
	fileMenu = new JMenu("File"); // un menu "file"
	editMenu = new JMenu("Edit"); // un menu "edit"
	helpMenu = new JMenu("Help"); // un menu "help"
		
	loadItem = new JMenuItem("Load"); // un item de un menu "Load"
	saveItem = new JMenuItem("Save"); // un item de un menu "Save"
	exitItem = new JMenuItem("Exit"); // un item de un menu "Exit"
		
	loadItem.addActionListener(this);
	saveItem.addActionListener(this);
	exitItem.addActionListener(this);
		
	//loadItem.setIcon(loadIcon);
	//saveItem.setIcon(saveIcon);
	//exitItem.setIcon(exitIcon);
	
        //Eventos al presionar una tecla
	fileMenu.setMnemonic(KeyEvent.VK_F); // Alt + f for file
	editMenu.setMnemonic(KeyEvent.VK_E); // Alt + e for edit
	helpMenu.setMnemonic(KeyEvent.VK_H); // Alt + h for help
	loadItem.setMnemonic(KeyEvent.VK_L); // l for load
	saveItem.setMnemonic(KeyEvent.VK_S); // s for save
	exitItem.setMnemonic(KeyEvent.VK_E); // e for exit
	//Eventos al presionar una tecla
        
        // agregar los submenus al menu "filemenu"
	fileMenu.add(loadItem);
	fileMenu.add(saveItem);
	fileMenu.add(exitItem);
	
        //agregar los menus a la barra de menus "menubar"
	menuBar.add(fileMenu);
	menuBar.add(editMenu);
	menuBar.add(helpMenu);
		
	this.setJMenuBar(menuBar);
	
	this.setVisible(true);
    }
    
    /**
     * Eventos al clicar en los submenus del menu file
     * @param e 
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource()==loadItem) {
            System.out.println("*beep boop* you loaded a file");
	}
	if(e.getSource()==saveItem) {
            System.out.println("*beep boop* you saved a file");
	}
	if(e.getSource()==exitItem) {
            System.exit(0);//cierra el programa
	}
        
    }

}
