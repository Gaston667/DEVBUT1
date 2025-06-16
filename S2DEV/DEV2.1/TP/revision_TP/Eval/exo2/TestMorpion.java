package revision_TP.Eval.exo2;
public class TestMorpion {

    // Possible source d'erreur si ya un import d'un truc de configuration
    public static void main(String[] args) {
        Configuration config1 = new Configuration();
        // Test 1 : position libre
        System.out.println("Confige 1 Case (0,0) libre ? " + config1.estLibre(0, 0)); // true attendu

        // Test 2 : jouer en (0,0)
        Configuration config2 = config1.jouer(0, 0, Configuration.CROIX);
        System.out.println("Après x en (0,0) case libre ? " + config2.estLibre(0, 0)); // false attendu

        // Test 3 : config1 est restée inchangée ?
        System.out.println("config1  (0,0) libre ? " + config1.estLibre(0, 0)); // true attendu

        // Test 4 : jouer en (1,1)
        Configuration config3 = config2.jouer(1, 1, Configuration.ROND);

        // Affichage optionnel pour voir la grille
        System.out.println("\nConfiguration finale :");
        config3.afficher();
    }
}
