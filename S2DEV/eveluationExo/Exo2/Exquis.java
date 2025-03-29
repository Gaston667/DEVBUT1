import  java.util.Random; // à ne jamais oublier

public class Exquis {
    private final Random aleatoire =new Random();
    private String[] phraseCOD;

    public Exquis(String args[]) {
        phraseCOD = new String[args.length]; // initialisation du tableau
        this.phraseCOD = args;
    }
    
    @Override
    public String toString(){
        return phraseCOD[aleatoire.nextInt(10)]; // C'est entre 0 a  9 donc c n-1 valeur
    }
}
