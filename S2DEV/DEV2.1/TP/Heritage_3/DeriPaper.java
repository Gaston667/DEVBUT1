import java.awt.print.Paper;

public class DeriPaper extends Paper{
	private float facteurDeConverssion = 72/25.4f;

	private float largeurA4 = 210 * facteurDeConverssion ; // Convesion de mm en point
	private float hauteurA4 = 297 * facteurDeConverssion; // Converssion  de mm en point
	private float marges = 30 * facteurDeConverssion; // je fais 30 car les marges c'est sur chaque côté

	public DeriPaper(){
		super();
		this.setSize(largeurA4,hauteurA4); // On definit la taille de la feuille 
		this.setImageableArea(marges, marges, largeurA4 - (2*marges), hauteurA4 - (2*marges)); //on definit la taille de zone imprimable
	}

	public double getMetricHeight()

	public double
	this.getImageableHeight()
	this.getImageableWidth()
	this.getImageableX()
	this.getImageableY()
	this.getWidth()

}

	 