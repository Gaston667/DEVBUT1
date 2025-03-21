import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/* Exo a finir car le sablier ne se desine pas */
public class Attente extends JComponent implements WindowListener{ 
	private int x = 0;
	private int y = 0;
	private int width = 60;
	private int heigth = 60;
	private boolean choix = false;
	private int[] abscisse =new int[]{0,60,0,60};
	private int[] ordonne =new int[]{60,0,60,0};

 	public Attente(){
        super();
    }

	@Override
	protected void paintComponent(Graphics pinceau){
		Graphics MonPinceau = pinceau.create();

		if (choix) {
			//MonPinceau.setColor(Color.MAGENTA); // Je donne une couleur au pinceau
        	MonPinceau.fillPolygon(this.abscisse,this.ordonne,4); //Je dessine avec fillPolygon pour le remplir
			System.out.println(this.ordonne[0]);
			//this.repaint();
		}else{
			if (!this.isOpaque()) {
				//bligatoire : on repeint toute la surface avec la couleur de fond
				MonPinceau.setColor(Color.GREEN);
				MonPinceau.fillRect(this.x,this.y,this.width,this.heigth);
			}
			//Maintenant on dessine notre composant
        	MonPinceau.setColor(Color.MAGENTA); // Je donne une couleur au pinceau
        	MonPinceau.fillOval(this.x,this.y,this.width,this.heigth); //Je dessine avec filloval pour le remplir
		}
		
	}

	public void windowActivated(WindowEvent evenement){
		this.choix = false;
		this.repaint();
	}     // premier plan

	public void windowClosed(WindowEvent evenement){}         // après fermeture
	public void windowClosing(WindowEvent evenement){}      // avant fermeture

	public void windowDeactivated(WindowEvent evenement){
		this.choix = true;
		this.repaint();
	}    // arrière-plan

	public void windowDeiconified(WindowEvent evenement){}    // restauration
	public void windowIconified(WindowEvent evenement){}      // minimisation
	public void windowOpened(WindowEvent evenement){}        // après ouverture*/


}