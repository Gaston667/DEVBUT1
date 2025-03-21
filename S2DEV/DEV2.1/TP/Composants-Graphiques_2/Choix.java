import javax.swing.*;
import java.awt.*;

public class Choix{
	public static void main(String[] args) {
		//On creer un objet pour servir de fenetre (donc un objet fenetre)
		JFrame window = new JFrame();

		// On configure la fenetre
		window.setSize(600, 300);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    	// des composant Boutton
    	JRadioButton boutton1 =	new JRadioButton("Gryffondor");
    	JRadioButton boutton2 =	new JRadioButton("Serdaigle");
    	JRadioButton boutton3 =	new JRadioButton("Serpentard");

    	ButtonGroup groupeDeBoutton =new ButtonGroup();
    	groupeDeBoutton.add(boutton1);
    	groupeDeBoutton.add(boutton2);
    	groupeDeBoutton.add(boutton3);
    	
    	// on configure l'etiquette
	    boutton1.setHorizontalAlignment(JRadioButton.CENTER);
	    boutton1.setVerticalAlignment(JRadioButton.BOTTOM);
	    boutton2.setHorizontalAlignment(JRadioButton.CENTER);
	    boutton2.setVerticalAlignment(JRadioButton.CENTER);
	    boutton3.setHorizontalAlignment(JRadioButton.CENTER);
	    boutton3.setVerticalAlignment(JRadioButton.TOP);
		
    	// on ajoute les composant dans la fenetre, au milieu
	    window.add(boutton1, BorderLayout.NORTH);
	    window.add(boutton2, BorderLayout.CENTER);
	    window.add(boutton3, BorderLayout.SOUTH);
	    

		// et on montre le resultat (on montre la fenetre avec le contenue)
	    window.setVisible(true);
	}
}