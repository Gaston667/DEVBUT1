import javax.swing.*;
import java.awt.*;

public class Tex extends JComponent{
    public Tex(){
        super();
    }   
    @Override
    public void paintComponent(Graphics pinceau){
        // obligatoire(recomander) : on crée un nouveau pinceau pour pouvoir le modifier plus tard
        // Pour ne pas melanger les pinceaux
        Graphics MonPinceau = pinceau.create();

        /* obligatoire : si le composant n'est pas censé être transparent 
        ne pas oublier le if this.Opaque() et aussi de nefinir la couleur 
        et de remplir le composant avec la couleur */

         //Maintenant on dessine notre composant
        MonPinceau.setColor(Color.BLUE); // Je donne une couleur au pinceau
        MonPinceau.drawString(">o<",30,30); //Je dessine le texte
    }
}
