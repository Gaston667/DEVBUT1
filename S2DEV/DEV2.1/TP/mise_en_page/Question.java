import javax .swing.*;
import java .awt.*;

public class Question{{
	public static void main(String[] args) {
		//On creer un objet pour servir de fenetre (donc un objet fenetre)
		JFrame window = new JFrame();

		// On configure la fenetre
		window.setSize(600, 300);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    	//on definit le Layout de la frame et on l'applique 
		GridLayout gmp = new GridLayout(taille, taille);
		window.setLayout(gmp);

		// des composant Boutton
    	JRadioButton boutton1 =	new JRadioButton("Gryffondor");
    	JRadioButton boutton2 =	new JRadioButton("Serdaigle");
    	JRadioButton boutton3 =	new JRadioButton("Serpentard");
    	JRadioButton boutton4 =	new JRadioButton("Poufsouffle");
	}
}