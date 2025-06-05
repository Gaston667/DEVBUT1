import java.awt.print.Paper;

public class DeriPaper extends Paper{
	private float facteurDeConverssionMP = 72/25.4f;
	private float facteurDeConverssionPM = 25.4f/72;

	private float largeurA4 = 210 * facteurDeConverssionMP ; // Convesion de mm en point
	private float hauteurA4 = 297 * facteurDeConverssionMP; // Converssion  de mm en point
	private float marges = 30 * facteurDeConverssionMP; // je fais 30 car les marges c'est sur chaque côté

	public DeriPaper(){
		super();
		this.setSize(largeurA4,hauteurA4); // On definit la taille de la feuille 
		this.setImageableArea(marges, marges, largeurA4 - (2*marges), hauteurA4 - (2*marges)); //on definit la taille de zone imprimable
	}

	public double getMetricHeight(){
		return getHeight()*facteurDeConverssionMP;
	}
	public double getMetricImageableHeight(){
		return getImageableHeight()* facteurDeConverssionPM;
	}
	public double getMetricImageableWidth(){
		return getImageableWidth()* facteurDeConverssionPM;
	}
	public double getMetricImageableX(){
		return getImageableX()* facteurDeConverssionPM;
	}
	public double getMetricImageableY(){
		return getImageableY()* facteurDeConverssionPM;
	}
	public double getMetricWidth(){
		return getWidth()* facteurDeConverssionPM;
	}

}

	 