import javax.swing.*;
import java.awt.*;	

public class Boutons{
	public static void main(String[] args){
		//On creer un objet pour servir de fenetre (donc un objet fenetre)
		JFrame window = new JFrame();

		// On configure la fenetre
		window.setSize(500, 300);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    	// un composant pour afficher du texte
	    JLabel etiquette = new JLabel("Ayoub le marrocain haha!!");

    	// des composant Boutton
    	JButton boutton1 =	new JButton("Ciquez ici pour voir sa tete");
    	JButton boutton2 =	new JButton("exit");
    	JButton boutton3 =	new JButton("Marroc");
    	JButton boutton4 =	new JButton("Rabat");
    	JButton boutton5 =	new JButton("Casablanca");

	    // on configure l'etiquette
	    etiquette.setHorizontalAlignment(JLabel.CENTER);
	   etiquette.setVerticalAlignment(JLabel.CENTER);


	    // on ajoute les composant dans la fenetre, au milieu
	    window.add(etiquette, BorderLayout.NORTH);
	    window.add(boutton1, BorderLayout.CENTER);
	    window.add(boutton3, BorderLayout.SOUTH);
	    window.add(boutton4, BorderLayout.WEST	);
	    window.add(boutton2, BorderLayout.SOUTH);
	    window.add(boutton5, BorderLayout.EAST);


	    // et on montre le resultat (on montre la fenetre avec le contenue)
	    window.setVisible(true);
		}
}