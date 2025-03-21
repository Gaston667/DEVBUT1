import java.util.Arrays;

public class Tri{
	public static void main(String[] args) {
		int[] tab = new int[args.length];
		int somme = 0;

		// On recupere les valeur de args dans tab pour les trier ensuite 
		for (int i = 0; i < args.length; i++) {
			tab[i] = Integer.parseInt(args[i]); // converti la classe string en int on utilise une methode de classe
		}	
		
		Arrays.sort(tab); // trie le tableau tab par ordre croissant

		// On affiche le tableau 
		for (int valeur : tab) {
			System.out.print(" "+ valeur+" ");
		}		 
		System.out.println();
	}
}