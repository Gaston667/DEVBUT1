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


	}
}