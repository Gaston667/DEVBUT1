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
		int a;
		int m;
		int j;
		int verifa = 0;

		if (this.mois == 1 || this.mois == 3 || this.mois == 5 || this.mois == 7 || this.mois == 8 || this.mois == 10 || this.mois == 12) {
			if (this.jour == 31) {
				j = 1; // jour du moi suivant
				verifa++;
			}
			else{
				j = this.jour + 1;
			}
		
		}else if (mois == 2) {
			if (this.annee % 4 == 0 && this.annee % 100 != 0) {
				if (this.jour==29) {
					j = 1; // jour du moi suivant
				}else{
					j = this.jour + 1;
				}
			}else if (this.annee % 400 == 0) {
				if (this.jour==29) {
					j = 1; // jour du moi suivant
				}else{
					j = this.jour + 1;
				}
			}else{
				if (this.jour==28) {
					j = 1; // jour du moi suivant
				}else{
					j = this.jour + 1;
				}
			}
		}else{
			if (this.jour == 30) {
				j = 1; // jour du mois suivant
				verifa++;
			}
			else{
				j = this.jour + 1;
			}
		}

		if (this.mois == 12) {
			if (j == 1) {
				m = 1;
				annee++;
			}else{
				m = this.mois;
			}
			
		}
		else{
			if (j == 1) {
				m = this.mois+1;
			}else{
				m = this.mois;
			}
		}

		if (verifa==2) {
			a = this.annee + 1;
		}else{
			a = this.annee;
		}



		return new Date(a, m, j);

	}
}	