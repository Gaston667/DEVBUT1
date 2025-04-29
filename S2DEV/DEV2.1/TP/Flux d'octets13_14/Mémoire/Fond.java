import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Fond extends JPanel implements ActionListener {
    String file = "couleur.bin";
    int c = 0;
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
                c = dis.readInt();
                if (c == 1) {
                    this.setBackground(Color.CYAN);   
                }else if (c ==2) {
                    this.setBackground(Color.MAGENTA);   
                }else if (c == 3) {
                    this.setBackground(Color.YELLOW);
                }else{
                    this.setBackground(Color.WHITE);
                }
            }catch (IOException e) {
                System.out.println("Erreur de lecture");
                this.setBackground(Color.WHITE);
            }

            try {
                dis.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
                        
        } catch (FileNotFoundException e) {
            this.setBackground(Color.WHITE);
            System.out.println("fichier pas trouver");
        }                
    }

    public void actionPerformed(ActionEvent evenement){
        try {
            FileOutputStream fos= new FileOutputStream(this.file);
            DataOutputStream dos= new DataOutputStream(fos);

            try{
                if(evenement.getActionCommand().equals("Cyan")) {
                    this.setBackground(Color.CYAN);
                    dos.writeInt(1);;
                }
                if(evenement.getActionCommand().equals("Magenta")) {
                    this.setBackground(Color.MAGENTA);
                    dos.writeInt(2);;
                } 
                if(evenement.getActionCommand().equals("Jaune")) {
                    this.setBackground(Color.YELLOW);
                    dos.writeInt(3);;
                }
            }catch (IOException e) {
                System.out.println("Erreur de lecture");
            }
            try {
                dos.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
                        
        } catch (FileNotFoundException e) {
            System.out.println("Erreur d'ouverture du fichier "+file+".");
        }        
        
    }

    

}
