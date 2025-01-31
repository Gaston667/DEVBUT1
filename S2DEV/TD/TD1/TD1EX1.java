import java.awt.Point;

public class TD1EX1{
	public static void main(String[] args) {
		Point p  = new Point(3,4);
		Point origine = new Point();

		// On clacule la norme
		double norme = p.distance(origine);
		System.out.println("Norme du vecteur A(3,4) : " + norme);
	}
}