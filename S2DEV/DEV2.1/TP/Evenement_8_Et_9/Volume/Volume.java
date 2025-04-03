import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Volume extends JPanel implements MouseWheelListener{
    private int volumeValue = 5; //je linitialise a 5
    private int volume_max = 10;
    private int size_cercle = 40;


    // Constructeur
    public Volume(){
        super();
        this.addMouseWheelListener(this);
    }
    
    //Le peintre
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g); //permet de netoyer la zone a dessiner
        this.setBackground(Color.BLACK);
        for(int i=0; i < volume_max; i++){
            int x = 20 + i * (10 +size_cercle);
            int y = 10;
            Disque disque =new Disque(x, y, size_cercle, size_cercle, i < volumeValue);
            System.out.println(i+10);
            disque.dessionons(g,i);
        }
    }

    @Override
    // Pas obliger de mettre un override car on ne recri pas du code
    public void mouseWheelMoved(MouseWheelEvent evenement){
        int nbclick = evenement.getWheelRotation(); 
        if (nbclick < 0 && volumeValue < volume_max) {
            volumeValue++;
        }
        else if (nbclick > 0 && volumeValue > 0) {
            volumeValue--;
        }
        repaint(); // je repaint
    }
}
