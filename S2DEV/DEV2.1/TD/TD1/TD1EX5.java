import java.awt.Point;

public class TD1EX5{
	public static void main(String[] args) {
		Point[] tabP = new Point[10];
		int aleatoire1, aleatoire2;
		for (int i=0;i<10;i++) {
			aleatoire1 = (int) Math.round(Math.random()*50);
			aleatoire2 = (int) Math.round(Math.random()*50);
			tabP[i]=new Point(aleatoire1,aleatoire2);
		}

		double distance=0;
		for (int i=0;i<10;i++ ){
			for (int j=0;j<10;j++) {
				distance = Math.max(distance, tabP[i].distance(tabP[j]));
			}
		}

		System.out.println(distance);
	}
}
