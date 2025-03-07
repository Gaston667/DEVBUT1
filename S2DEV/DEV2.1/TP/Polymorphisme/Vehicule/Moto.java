public class Moto implements Vehicule{
    String type;
    int nbrR;
    //Constructeur 
    public Moto(){
    	this.type = "Moto";
    	this.nbrR = 2;
    }

    public String sorte(){
    	return this.type;
    }

    public int nbRoues(){
    	return nbrR;
    }
}