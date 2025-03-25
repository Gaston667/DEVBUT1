import javax.print.DocFlavor.STRING;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Playlist extends JPanel implements MouseWheelListener{
    // Constructeur
    public Playlist(){
        super();
        this.addMouseWheelListener(this);
        // Ajoute de musiaue dans une liste
        String[] musiques = new String[20];
        musiques[0] = "Bohemian Rhapsody - Queen";
        musiques[1] = "Shape of You - Ed Sheeran";
        musiques[2] = "Blinding Lights - The Weeknd";
        musiques[3] = "Imagine - John Lennon";
        musiques[4] = "Billie Jean - Michael Jackson";
        musiques[5] = "Someone Like You - Adele";
        musiques[6] = "Stairway to Heaven - Led Zeppelin";
        musiques[7] = "Hotel California - Eagles";
        musiques[8] = "Hallelujah - Leonard Cohen";
        musiques[9] = "Smells Like Teen Spirit - Nirvana";
        musiques[10] = "Rolling in the Deep - Adele";
        musiques[11] = "Hey Jude - The Beatles";
        musiques[12] = "Like a Rolling Stone - Bob Dylan";
        musiques[13] = "I Will Always Love You - Whitney Houston";
        musiques[14] = "Thriller - Michael Jackson";
        musiques[15] = "Lose Yourself - Eminem";
        musiques[16] = "Sweet Child O' Mine - Guns N' Roses";
        musiques[17] = "Dancing Queen - ABBA";
        musiques[18] = "Let It Be - The Beatles";
        musiques[19] = "My Heart Will Go On - Celine Dion";

        //Cration des Jlabel
        for(String musique : musiques){
            JLabel m=new JLabel(musique);
            this.add(m);
        }

    }
    /*
    //Le peintre
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g); //permet de netoyer la zone a dessiner
        setBackground(Color.BLACK);
        for(int i=0; i < volume_max; i++){
            int x = 20 + i * (10 +size_cercle);
            int y = 10;
            Disque disque =new Disque(x, y, size_cercle, size_cercle, i < volumeValue);
            System.out.println(i+10);
            disque.dessionons(g,i);
        }
    }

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
    }*/
}
