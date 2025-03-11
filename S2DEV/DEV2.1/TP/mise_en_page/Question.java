/*import javax.swing.*;
import java.awt.*;

public class Question{
	public static void main(String[] args) {
		//On creer un objet pour servir de fenetre (donc un objet fenetre)
		JFrame window = new JFrame();

		// On configure la fenetre
		window.setSize(600, 300);
    	window.setLocationRelativeTo(NULL);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


		// Je defini un panneeau pour contenir les bouttons
    	JPanel container =new JPanel();

    	// Je cahnge de layout sur mon panel
    	FlowLayout gestionnaire = new FlowLayout(FlowLayout.CENTER);
		container.setLayout(gestionnaire);

    	

    	//Je defini le lable 
		JLabel question =new JLabel("Aimez-vous les chiens ?");
    	container.add(question);

		// creation des composant Boutton
    	JRadioButton boutton1 =	new JRadioButton("Oui");
    	JRadioButton boutton2 =	new JRadioButton("Non");
    	JRadioButton boutton3 =	new JRadioButton("NSPP");

    	//ajout des bouton dans le panel
    	container.add(boutton1);
    	container.add(boutton2);
    	container.add(boutton3);


    	//Ajout du panel dans la fenetre
    	window.add(container);

    	//Affichage de la fentre
    	window.setVisible(true);

	}
}
*/

import javax.swing.*;
import java.awt.*;

public class Question {
    public static void main(String[] args) {
        // Création de la fenêtre
        JFrame window = new JFrame("Question");

        // Configuration de la fenêtre
        window.setSize(300, 150);
        window.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout()); // Utilisation de BorderLayout

        // Création d'un panneau central pour contenir les éléments
        JPanel panelPrincipal = new JPanel(new FlowLayout(FlowLayout.CENTER));

        // Ajout de la question
        JLabel question = new JLabel("Aimez-vous les chiens ?");
        panelPrincipal.add(question);

        JLabel question2 = new JLabel("");
        window.add(question2, BorderLayout.NORTH);

        // Création d'un sous-panneau pour les boutons avec FlowLayout
        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER));

        // Création des boutons radio
        JRadioButton bouton1 = new JRadioButton("Oui");
        JRadioButton bouton2 = new JRadioButton("Non");
        JRadioButton bouton3 = new JRadioButton("NSPP");

        // Regroupement des boutons pour une sélection unique
        ButtonGroup group = new ButtonGroup();
        group.add(bouton1);
        group.add(bouton2);
        group.add(bouton3);

        // Ajout des boutons au sous-panneau
        panelBoutons.add(bouton1);
        panelBoutons.add(bouton2);
        panelBoutons.add(bouton3);

        // Ajout des éléments dans le panneau principal
        panelPrincipal.add(panelBoutons);

        // Ajout du panneau principal au centre de la fenêtre
        window.add(panelPrincipal, BorderLayout.CENTER);

        // Affichage de la fenêtre
        window.setVisible(true);
    }
}
