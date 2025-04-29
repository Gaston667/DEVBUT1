import javax.swing.*;
import java.awt.*;
import java.io.*;
import  java.awt.event.*;



public class Case extends JButton implements MouseListener{    

    public Case(){
        super();  
        //this.setPreferredSize(new Dimension(40, 40));
        this.setBackground(Color.BLUE);
        //this.setBorderPainted(false);
    }   
    
    // Événements souris
    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();

        //for (Object elem : ) {
            
        //}

        if(source instanceof JLabel){
            JLabel clique = (JLabel) source; //on fait un cast
            clique.setBackground(Color.LIGHT_GRAY);
            labaselectionne = clique;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        Object source = e.getSource();
        if(source instanceof JLabel){
            JLabel survole = (JLabel) source; //on fait un cast
            if(survole != labaselectionne){
                survole.setBackground(Color.CYAN);
            }
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        Object source = e.getSource();
        if(source instanceof JLabel){
            JLabel survols = (JLabel) source; //on fait un cast
            if(survols != labaselectionne){
                survols.setBackground(Color.WHITE);
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // rien à faire ici pour l'instant
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // rien à faire ici pour l'instant
    }
    
                
}