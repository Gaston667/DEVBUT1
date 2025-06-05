import java.awt.*;
import  java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Playlist extends JPanel implements MouseListener{
    private JLabel[] listeLabels;
    private  JLabel labaselectionne = null;
    // Constructeur
    public Playlist(){
        super();
        this.addMouseListener(this);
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

        // J'ai changé de layout pour que les jlabel soit colé au bord 
        GridLayout gestionnaire = new GridLayout(20, 0);
        this.setLayout(gestionnaire);

        // Initialison du tableau
        listeLabels =new JLabel[20];

        //Cration des Jlabel
        for (int i = 0; i < 20; i++) {
            JLabel m=new JLabel(musiques[i]);
            m.setBorder(new EmptyBorder(10, 5, 10, 5)); // top, left, bottom, right
            m.setOpaque(true);
            m.addMouseListener(this); // on ajoute a m un ecouteur( de type mouselistner qui est this(le panel))
            this.add(m);
            listeLabels[i] = m; // On garde le label en mémoire
        }

    }
    
    // Événements souris
    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();

        for (JLabel elem : listeLabels) {
            if(elem != source){
                elem.setBackground(Color.WHITE);
            }
        }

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
