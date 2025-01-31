

public class Somme{
	public static void main(String[] args) {
		int somme = 0;
		for (int i = 0; i < args.length; i++) {
			somme += Integer.parseInt(args[i]); // converti la classe string en int on utilise une methode de classe
		}

		System.out.println("La somme est: "+ somme);		 
	}
}