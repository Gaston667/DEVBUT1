public class Fraction{
	private int numerateur;
	private int denominateur;

	//Constructeur d'une Fraction generique 
	public Fraction(int n, int d){
		this.numerateur = n;
		this.denominateur = d;
		this.reducteur_frac();
	}

	// Constructeur d'une Fraction Entiere
	public Fraction(int n){ 

		this.numerateur = n;
		this.denominateur = 1;
	}

	// Fonction qui gere l'afichage
	public String toString(){
		return this.numerateur+"/"+this.denominateur;
	}

	//Fonction pour additionner deux fraction
		/*	On a deux methode:
			soit on modifie l'objet ou 
			on renvoie une nouvelle fraction
		*/
	// J'ai choisie de renvoyé une nouvelle fraction
	public Fraction add(Fraction f){
		int n,d;
		d = this.denominateur * f.denominateur;
		n = this.denominateur*f.numerateur + this.numerateur*f.denominateur;
		Fraction res =new Fraction(n,denominateur);
		res.reducteur_frac();
		return res;
	}

	// Fonction qui verifie l'egalite 
	public boolean equals(Fraction f){
		return this.numerateur*f.denominateur == this.denominateur*f.numerateur;
	}

	// Cette fonction permet de calcluer le pgcd entre le numerateur 
	//  et le denominateur  
	private static int pgcd (int a, int b){
		int res;
		for (int i=math.min(a,b); i>1; i--) {
			if (a%i==0 && b%i==0) {
				res = i;
				break;
			}
		}
		return res;
	}

	public void reducteur_frac(){
		int pgcd = Fraction.pgcd(this.numerateur, this.denominateur);
		this.numerateur /= pgcd;
		this.denominateur /= pgcd;
	}
}