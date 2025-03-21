public class Date{
	// Definissons les attributs
	int annee;
	int jour;
	int mois;

	//On definit le constructeur 
	public Date(int a, int m, int j){
		this.annee = a;
		this.mois = m;
		this.jour = j;
	}

	public String toString(){
		return this.annee+"-"+this.mois+"-"+this.jour;
	}

	public Date lendemain(){
		if(mois==12 && jour && 31)
	}
}	