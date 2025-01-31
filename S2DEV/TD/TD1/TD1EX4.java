


public class TD1EX4{
	public static void main(String[] args) {
		// On parcours le tableau dans l'ordre inverse 
		for (int i = args[0].length()-1; i >= 0 ; --i) {
			System.out.print(args[0].charAt(i));
		}
		System.out.println();
	}
}
