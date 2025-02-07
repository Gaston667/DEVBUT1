import javax.swing.*;
import java.awt.*;

public class Choix{
	public static void main(String[] args) {
		//On creer un objet pour servir de fenetre (donc un objet fenetre)
		JFrame window = new JFrame();

		GridLayout gestionnaire = new GridLayout(4, 1);
	
		// On configure la fenetre
		window.setSize(600, 300);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    		//On dit que la fenetre prend ce nouveau type de layout et non pas celui par defaut
    		window.setLayout(gestionnaire);

    	// des composant Boutton
    	JRadioButton boutton1 =	new JRadioButton("Gryffondor");
    	JRadioButton boutton2 =	new JRadioButton("Serdaigle");
    	JRadioButton boutton3 =	new JRadioButton("Serpentard");
    	JRadioButton boutton4 =	new JRadioButton("Poufsouffle");

    	ButtonGroup groupeDeBoutton =new ButtonGroup();
    	groupeDeBoutton.add(boutton1);
    	groupeDeBoutton.add(boutton2);
    	groupeDeBoutton.add(boutton3);
    	groupeDeBoutton.add(boutton4);
    	
    	// on ajoute les composant dans la fenetre, au milieu
	    window.add(boutton1);
	    window.add(boutton2);
	    window.add(boutton3);
	    window.add(boutton4);

	    

		// et on montre le resultat (on montre la fenetre avec le contenue)
	    window.setVisible(true);
	}
}