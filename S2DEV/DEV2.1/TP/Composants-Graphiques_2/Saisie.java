import javax.swing.*;
import java.awt.*;

public class Saisie{
	public static void main(String[] args) {

		// On creer notre objet fenetre 
		JFrame window = new JFrame();

		// On configure la fenetre
		window.setSize(500, 500);
		window.setLocation(300, 200);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// Evenement de ferneture

		// Creation du composant champ text
		JTextField champText = new JTextField("Champ de texte le long du bord inférieur.");
		//On definit la couleur de fond et de text
		champText.setForeground(Color.GREEN);
		champText.setBackground(Color.GRAY);


		//Creation du composant zone text
		JTextArea zoneText = new JTextArea("Zone de Text, avec du vert sur du noir.");
		//On definit la couleur de fond et de text
		zoneText.setForeground(Color.GREEN);
		zoneText.setBackground(Color.BLACK);

		// Gestion de depassement en c'est le overfow sur le html
		zoneText.setLineWrap(true); // pour \n
		JScrollPane boiteDeScrolling = new JScrollPane(zoneText); // Pour le depacement vertical


		// Ajout des composant a la fenetre
		window.add(champText, BorderLayout.SOUTH);
		window.add(boiteDeScrolling, BorderLayout.CENTER);


		// On affiche la fenetre
		window.setVisible(true);
	}
}