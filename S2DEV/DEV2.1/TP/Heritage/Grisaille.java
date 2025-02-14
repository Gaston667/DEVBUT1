import java.awt.*;
import javax.swing.*;

public class Grisaille{

	public static void main(String[] args){

		// On va creer un objet pour servire de fenetre
		JFrame window = new JFrame();

		// on configure la fenetre
		window.setSize(400, 300);
		window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    	//On  definit la couleur
    	Gris legris =new Gris(190);
    	//On definit un panel(une case) et on l'ajoute a la fentre 
		JPanel panel =new JPanel();
		window.add(panel);
		// On defini le background
		panel.setBackground(legris);

		//Affichage de la Fenetre 
		window.setVisible(true);
	}
}