package pkg064_slideruso;
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;
public class SliderDemo implements ChangeListener{

    JFrame frame;
    JPanel panel;
    JLabel label;
    JSlider slider;
    
    public SliderDemo(){
        
        frame = new JFrame("Slider demo");
        panel = new JPanel();
        label = new JLabel();
        slider = new JSlider(0,100,50);
        
        slider.setPreferredSize(new Dimension(400,200));
        slider.setPaintTicks(true);// mostrar lineas(regla) menores
        slider.setMinorTickSpacing(10);// mostrar lineas(regla) menores - espaciado
        slider.setPaintTrack(true); // mostrar lineas(regla) mayores
        slider.setMajorTickSpacing(25); // mostrar lineas(regla) mayores - espaciado
        slider.setPaintLabels(true);// mostrar texto
        slider.setFont(new Font("Consolas", Font.BOLD, 16));
            //fuente del componente
        slider.setOrientation(SwingConstants.VERTICAL);
            // slider vertical
            
        slider.addChangeListener(this);
        
        label.setText("°C = " + slider.getValue());
        label.setFont(new Font("Consolas", Font.BOLD, 16));
            //fuente del componente
        
        panel.add(slider);
        panel.add(label);
        frame.add(panel);
        frame.setSize(420,420);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    
    @Override
    public void stateChanged(ChangeEvent e) {
        label.setText("°C = " + slider.getValue());
        
    }
    
}
