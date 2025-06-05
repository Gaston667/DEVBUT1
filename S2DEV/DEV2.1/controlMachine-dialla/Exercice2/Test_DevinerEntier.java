public class Test_DevinerEntier {
    public static void main(String[] args) {

        DevinerEntier nbAleatoire =new DevinerEntier();
        int moitie=50;
        boolean pasfini = true;

        while (pasfini) {
            if (nbAleatoire.estPlusPetitQue(moitie) == -1) {
                moitie = moitie + 1;
                System.out.println("le nombre est plus petit que : "+ moitie);
            }
            else if (nbAleatoire.estPlusPetitQue(moitie) == 1) {
                moitie = moitie +1;
                System.out.println("le nombre est plus garnd que : "+ moitie);

            }
            else if (nbAleatoire.estPlusPetitQue(moitie) == 0) {
               System.out.println("le nombre est choisi est : "+ moitie);
               pasfini = false;
            }
        }
        
    }
}
