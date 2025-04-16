import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Fond extends JPanel implements ActionListener {
    String file = "couleur.bin";
    char c = 'w';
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
        try {
            FileInputStream fis= new FileInputStream(this.file);
            DataInputStream dis= new DataInputStream(fis);

            try{
                c = dis.readChar();
            }catch (IOException e) {
                System.out.println("Erreur de lecture");
            }

            try {
                dis.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
                        
        } catch (FileNotFoundException e) {
            this.setBackground(Color.WHITE);
        }        

        
    }

    public void actionPerformed(ActionEvent evenement){
        try {
            FileOutputStream fos= new FileOutputStream(this.file);
            DataOutputStream dos= new DataOutputStream(fos);

            try{
                if(evenement.getActionCommand().equals("Cyan")) {
                    this.setBackground(Color.CYAN);
                }
                if(evenement.getActionCommand().equals("Magenta")) {
                    this.setBackground(Color.MAGENTA);
                    dos.writeChar();
                } 
                if(evenement.getActionCommand().equals("Jaune")) {
                    this.setBackground(Color.YELLOW);
                }
            }catch (IOException e) {
                System.out.println("Erreur de lecture");
            }

            try {
                dis.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
                        
        } catch (FileNotFoundException e) {
            System.out.println("Erreur d'ouverture du fichier "+file+".");
        }        
        
    }

    

}
