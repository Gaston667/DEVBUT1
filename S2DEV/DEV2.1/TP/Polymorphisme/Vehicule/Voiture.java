public class Voiture implements Vehicule{
    // Attributs
    String type;
    int nbrR;

    //Constructeur 
    public Voiture(){
    	this.type = "Voiture";
    	this.nbrR = 4;
    }

    public String sorte(){
    	return this.type;
    }

    public int nbRoues(){
    	return nbrR;
    }
}