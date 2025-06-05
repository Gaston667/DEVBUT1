import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Degres extends JPanel implements KeyListener {

    public Degres(){
       /* GridLayout gestionnaire = new GridLayout(2, 2);
        this.setLayout(gestionnaire);*/

        // Creation du composant champ text
        JTextField Celsius = new JTextField(20);
        JTextField Farenheit= new JTextField(20);
        Celsius.setForeground(Color.BLACK);
		Celsius.setBackground(Color.WHITE);
        Farenheit.setForeground(Color.BLACK);
		Farenheit.setBackground(Color.white);

        JLabel Jc =new JLabel("°C");
        JLabel Jf =new JLabel("°F");

        // Ajout des composant a la fenetre
        this.add(Celsius);
        this.add(Jc);
        this.add(Farenheit);
        this.add(Jf);        
    }

    public void keyPressed(KeyEvent e)
    public void actionPerformed(ActionEvent e){
        int n = Integer.parseInt(.getActionCommand());    
        float f = (n-32) / 1.8f;    
        System.out.println(f);
    }

    
}
