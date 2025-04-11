import java.util.Random;

public class DevinerEntier {
    // je cree une instance de la classe Random qui me permetra de générer des nombre aléatoire(pseudo aléatoire)
    private final Random generateurAleatoire =new Random();
    private int entier = 0; // variable demander a la question 1

    // Question 1 constructeur 1
    public DevinerEntier(int e){
        entier = e;
    }

    // Question 1 constructeur 2
    public DevinerEntier(){
        entier = generateurAleatoire.nextInt(101); // C'est entre 0 et 100 donc c'est 101 - 1
    }

    // Question 2
    public int estPlusPetitQue(int e){
        if (entier < e) {
            return -1;
        }else if (entier == e) {
            return 0;
        }else{
            return 1;
        }
    }

    public int getEntier(){
        return this.entier;
    }
}
