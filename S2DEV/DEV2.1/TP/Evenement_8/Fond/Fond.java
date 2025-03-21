import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Fond extends JPanel implements ActionListener {
    
    public Fond(){
        super();
        JButton cyan =new JButton("Cyan");
        this.add(cyan);
        cyan.addActionListener(this);
        JButton magenta =new JButton("Magenta");
        this.add(magenta);
        magenta.addActionListener(this);
        JButton Jaune =new JButton("Jaune");
        this.add(Jaune);
        Jaune.addActionListener(this);
    }

    public void actionPerformed(ActionEvent evenement){
        if(evenement.getActionCommand().equals("Cyan")) {
            this.setBackground(Color.CYAN);
        }
        if(evenement.getActionCommand().equals("Magenta")) {
            this.setBackground(Color.MAGENTA);
        } 
        if(evenement.getActionCommand().equals("Jaune")) {
            this.setBackground(Color.YELLOW);
        }  
    }

    

}
