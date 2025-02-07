import javax.swing.*;
import java.awt.*;

public class Damier{
	public static void main(String[] args){
		// On recupe la taille
		int taille = Integer.parseInt(args[0]);
		System.out.println(taille);

		//On creer un objet pour servir de fenetre (donc un objet fenetre)
		JFrame window = new JFrame();

		// On configure la fenetre
		window.setSize(600, 300);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 

		//On  definit les couleur
		Color blanc =new Color(255,255,255);

		//on definit le Layout de la frame et on l'applique 
		GridLayout gmp = new GridLayout(taille, taille);
		window.setLayout(gmp);

		// On vas faire une une boucle qui vas nous creer les case=panel
		for (int ligne=0; ligne<taille; ligne++) {
			for (int col= 0; col<taille; col++) {
			if ((ligne+col)%2 == 0) {
					JPanel panel =new JPanel();
					window.add(panel);
					panel.setBackground(blanc);
				}else {
					JPanel panel =new JPanel();
					window.add(panel);
					panel.setBackground(Color.CYAN);
				}
			}
		}

	    window.setVisible(true);
	}
}



