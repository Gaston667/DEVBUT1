//import java.util.Arrays;

public class Grille{
	public static void main(String[] args){
		if (args.length > 1) {
			System.out.println("Il faut entre un seul entier et pas deux ");
			return;
		}
		int n = Integer.parseInt(args[0])*2+1;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j <= n; j++) {
				if (i%2 == 0 && j%2 == 1) {
					System.out.print("+");	
				}
				if(i%2 == 0 && j%2 == 1 && j!= n){
					System.out.print("-");
				}
				if(i%2 == 1 && j%2 == 0){
					System.out.print("|");
				}
				if(i%2 == 1 && j%2 == 1 && j!= n){
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}	
}