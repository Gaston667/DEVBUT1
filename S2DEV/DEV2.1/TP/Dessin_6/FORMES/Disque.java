import	javax.swing.*;
import java.awt.*;

public class Disque extends JComponent {
	int x = 5;
	int y = 5;
	int width = 90;
	int heigth = 90;
    public Disque(){
    	super();
    }
    @Override
    protected void paintComponent(Graphics pinceau){
        super.paintComponent(pinceau);
    	// obligatoire(recomander) : on crée un nouveau pinceau pour pouvoir le modifier plus tard
        // Pour ne pas melanger les pinceau
    	Graphics MonPinceau = pinceau.create();

        /*obligatoire : si le composant n'est pas censé être transparent (Tout le composant)
        ne pas oublier le if this.Opaque() et aussi de nefinir la couleur 
        et de remplir le composant avec la couleur */
        //if(this.isOpaque()){
        	// obligatoire : on repeint toute la surface avec la couleur de fond
        	//MonPinceau.setColor(Color.GREEN); // On definit la couleur du pinceau
            //MonPinceau.fillRect(this.x,this.y,this.heigth,this.heigth);       //}

        //Maintenant on dessine notre composant
        MonPinceau.setColor(Color.GREEN); // Je donne une couleur au pinceau
        MonPinceau.fillOval(this.x,this.y,this.width,this.heigth); //Je dessine avec filloval pour le remplir
    }
}
