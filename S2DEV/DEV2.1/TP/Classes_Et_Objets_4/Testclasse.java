public class Testclasse{
	public static void main(String[] args) {
		ProgressionCompteur nbin =new ProgressionCompteur();

		for (int i=0; i<10; i++) {	
			if (i>=5 && i<=9) {
				System.out.println(nbin);
			}
			nbin.plusUn();
		}

		Date today =new Date(2025,02,07);
		System.out.println(today);
		Date lendemain = today.lendemain();
		System.out.println(lendemain);
		System.out.println();
		System.out.println("Fin du moi test jenvier 31:");
		Date lastday =new Date(2025,1,31);
		System.out.println(lastday);
		Date nextmouth = lastday.lendemain();
		Date suivantmoi = nextmouth.lendemain();
		System.out.println(nextmouth);
		System.out.println(suivantmoi);
		System.out.println();

		System.out.println("Fin du moi test Avril 30:");
		Date avril =new Date(2025,4,30);
		System.out.println(avril);
		Date mai = avril.lendemain();
		System.out.println(mai);
		Date mai1 = mai.lendemain();
		System.out.println(mai1);
		System.out.println();

		System.out.println("Fin du moi test 29:");
		Date fev =new Date(2024,2,28);
		System.out.println(fev);
		Date suivant = fev.lendemain();
		System.out.println(suivant);
		Date mars = suivant.lendemain();
		System.out.println(mars);
		System.out.println();

		System.out.println("Fin de annee 2025:");
		Date anne25 =new Date(2025,12,30);
		System.out.println(anne25);
		Date suivantjourann = anne25.lendemain();
		System.out.println(suivantjourann);
		Date nextjourann = suivantjourann.lendemain();
		System.out.println(nextjourann);

		System.out.println();

		System.out.println("Fin du moi test 28:");
		Date fev2 =new Date(2026,2,27);
		System.out.println(fev2);
		Date suivant2 = fev2.lendemain();
		System.out.println(suivant2);
		Date mars2 = suivant2.lendemain();
		System.out.println(mars2);





	}
}