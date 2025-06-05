public class Metrique{
	public static void main(String[] args) {
		DeriPaper feuille = new DeriPaper();
		
		System.out.println("Dimensions de la feuille A4 (en mm) :");
        System.out.println("Largeur : " + feuille.getMetricWidth() + " mm");
        System.out.println("Hauteur : " + feuille.getMetricHeight() + " mm");

        System.out.println("\nZone imprimable (en mm) :");
        System.out.println("X : " + feuille.getMetricImageableX() + " mm");
        System.out.println("Y : " + feuille.getMetricImageableY() + " mm");
        System.out.println("Largeur : " + feuille.getMetricImageableWidth() + " mm");
        System.out.println("Hauteur : " + feuille.getMetricImageableHeight() + " mm");
	}
}