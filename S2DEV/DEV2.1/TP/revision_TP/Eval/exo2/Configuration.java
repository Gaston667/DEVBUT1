package revision_TP.Eval.exo2;
public class Configuration {
    private char[][] grille;

    public static final int TAILLE = 3;
    public static final char ROND = 'O';
    public static final char CROIX = 'X';
    public static final char VIDE = ' ';

    public Configuration(){
        grille =new char[Configuration.TAILLE][Configuration.TAILLE];
        for (int ligne = 0; ligne < Configuration.TAILLE; ligne++) {
            for (int col = 0; col < Configuration.TAILLE; col++) {
                grille[ligne][col] = Configuration.VIDE;
            }
        }
    }

    public boolean estLibre(int ligne, int col){
        boolean res;
        if (this.grille[ligne][col] == Configuration.VIDE) {
            res = true;
        }else{
            res = false;
        }
        return res;
    }

    /* Pour le jouer il ya deux option voici la premiere */
    /*public void jouer(int l, int c, char joueur){
        if (!estLibre(l, c)) {
            throw new IllegalArgumentException("Case déjà occupée !");
        }else if (joueur != this.CROIX || joueur != this.ROND) {
            throw new IllegalArgumentException("Symbole invalide ! X ou O autorise");
        }else{
            this.grille[l][c] = joueur;
        }
    }*/

    /* Voici la seconde option, pourquoi je fais ça car 
    il est indiquer que jouer dois renvoyer une nouvelle configuration.*/

    // Je creer un nouveau constructeur.
    // un onstructeur privé utilisé par la méthode jouer pour copier une configuration.
    public Configuration(char[][] exgrille){
        grille = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grille[i][j] = exgrille[i][j];
            }
        }

    }


    public Configuration jouer(int l, int c, char joueur){
        if (!estLibre(l, c)) {
            throw new IllegalArgumentException("Case déjà occupée !");
        }
        
        if (joueur != Configuration.CROIX && joueur != Configuration.ROND) {
            throw new IllegalArgumentException("Symbole invalide ! X ou O autorise");
        }
        
        Configuration nouvelle_config =new Configuration(this.grille);
        nouvelle_config.grille[l][c] = joueur;

        return  nouvelle_config;
    }

    public void afficher() {
        for (int i = 0; i < 3; i++) {
            System.out.print("|");
            for (int j = 0; j < 3; j++) {
                System.out.print(grille[i][j] + "|");
            }
            System.out.println();
        }
    }
}
