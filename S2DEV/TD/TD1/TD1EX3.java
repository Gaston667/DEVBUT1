


public class TD1EX3{
	public static void main(String[] args) {
		double[] tab = new double[10];
		double somme = 0 ;

		// Initialisation du tableau tab 
		for (int i = 0; i < tab.length; ++i) {
			tab[i] = Math.random();
			//Calcul la somme de tout les elements de tab 
			somme += tab[i];
		}

		System.out.println("La moyenne est: "+somme/tab.length+". Tu peux verif si tu veux!");
	}
}
