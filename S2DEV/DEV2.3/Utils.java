public class Utils {


    /**
 * GUIDE RIGHT BICEP — Tester de manière complète et intelligente
 *
 * Cette méthode permet de concevoir des tests unitaires robustes,
 * quel que soit le contexte (méthode mathématique, API, interface, etc.).
 *
 * Voici comment l’appliquer de manière GÉNÉRALE :
 *
 * R – Range (Plage de valeurs) :
 *     Tester avec des valeurs normales, min, max.
 *     Que donne la méthode avec 0 ? avec 1 ? avec 1000 ?
 *
 * I – Invalid (Entrées invalides) :
 *     Tester ce qui ne devrait PAS marcher (null, vide, mauvais format...).
 *     Est-ce que le programme gère bien les erreurs ?
 *
 * G – Good (Cas classiques) :
 *     Tester les cas attendus et simples.
 *     Quand tout va bien, est-ce que le bon résultat est retourné ?
 *
 * H – High (Grand volume / valeurs extrêmes) :
 *     Tester avec des données énormes ou des valeurs très grandes.
 *     Que se passe-t-il avec 1 million d’éléments ?
 *
 * T – Time (Performance / temps) :
 *     Vérifier que la méthode est rapide même avec beaucoup d’entrées.
 *     Est-ce qu’elle reste rapide ? Peut-on fixer un timeout ?
 *
 * B – Boundaries (Limites) :
 *     Tester les valeurs juste autour d’un seuil critique.
 *     Si 18 ans est une limite, tester avec 17, 18, 19.
 *
 * I – Inverses (Opérations inverses) :
 *     Appliquer une action, puis l’inverse, et vérifier que l’état est inchangé.
 *     Ajouter puis supprimer un élément → l’état doit revenir comme avant.
 *
 * C – Cross-check (Vérification croisée) :
 *     Comparer le résultat avec une autre source fiable (formule, méthode standard, calcul manuel…).
 *     Peut-on vérifier le résultat avec une autre méthode ?
 *
 * E – Errors (Erreurs attendues) :
 *     Tester que les erreurs ou exceptions sont bien levées dans les bons cas.
 *     Est-ce qu’une division par zéro déclenche bien une ArithmeticException ?
 *
 * P – Performance (Encore !) :
 *     Refaire des tests lourds en termes de mémoire, de charge CPU, etc.
 *     Le programme tient-il sous pression ?
 *
 *     En résumé : pour chaque méthode que tu veux tester,
 *     demande-toi : « Ai-je couvert tous les cas du RIGHT BICEP ? »
 */


    /**
     * Retourne le plus grand entier d'un tableau.
     * @param tab tableau d'entiers non nul et non vide
     * @return le maximum
     */
    public static int maximum(int[] tab) {
        // PRÉCONDITION : vérifier que le tableau n'est pas nul
        assert tab != null : "Le tableau ne doit pas être null";

        // PRÉCONDITION : vérifier qu'il contient au moins un élément
        assert tab.length > 0 : "Le tableau ne doit pas être vide";

        // Initialisation : on suppose que le premier élément est le maximum
        int max = tab[0];

        // Parcours des autres éléments
        for (int i = 1; i < tab.length; i++) {
            if (tab[i] > max) {
                max = tab[i]; // mise à jour si on trouve plus grand
            }
        }

        // POSTCONDITION : max doit être ≥ à tous les éléments du tableau
        for (int n : tab) {
            assert max >= n : "Le résultat doit être supérieur ou égal à tous les éléments";
        }

        return max;
    }
}


// assertEquals(a, b)	Vérifie que a == b
// assertTrue(cond)	Vérifie que la condition est vraie
// assertFalse(cond)	Vérifie que la condition est fausse
// assertNull(obj)	Vérifie que l’objet est null
// assertNotNull(obj)	Vérifie que l’objet n’est pas null
// assertArrayEquals(a, b)	Vérifie que deux tableaux sont égaux
// assertThrows()	Vérifie qu'une exception est levée


// import org.junit.Test;
// import static org.junit.Assert.*;

// public class UtilsTest {

//     // R : Range (valeurs normales, min, max)
//     @Test
//     public void testRange() {
//         assertEquals(8, Utils.maximum(new int[]{1, 5, 8, 3}));
//         assertEquals(-1, Utils.maximum(new int[]{-1, -2, -3}));
//     }

//     // I : Invalid (valeurs interdites)
//     @Test(expected = AssertionError.class)
//     public void testInvalid_null() {
//         Utils.maximum(null); // doit lever une erreur d'assertion
//     }

//     @Test(expected = AssertionError.class)
//     public void testInvalid_empty() {
//         Utils.maximum(new int[]{}); // tableau vide → erreur
//     }

//     // G : Good values (cas classiques)
//     @Test
//     public void testGood() {
//         assertEquals(100, Utils.maximum(new int[]{100}));
//         assertEquals(42, Utils.maximum(new int[]{10, 42}));
//     }

//     // H : High values (valeurs extrêmes)
//     @Test
//     public void testHigh() {
//         int[] big = new int[1000];
//         for (int i = 0; i < big.length; i++) big[i] = i;
//         assertEquals(999, Utils.maximum(big));
//     }

//     // T : Time / performance
//     @Test(timeout = 100) // en millisecondes
//     public void testTime() {
//         int[] big = new int[1_000_000];
//         for (int i = 0; i < big.length; i++) big[i] = i;
//         assertEquals(999_999, Utils.maximum(big));
//     }

//     // B : Boundaries (bords de tableau)
//     @Test
//     public void testBoundaries() {
//         assertEquals(1, Utils.maximum(new int[]{1}));
//         assertEquals(2, Utils.maximum(new int[]{2, 1}));
//         assertEquals(2, Utils.maximum(new int[]{1, 2}));
//     }

//     // I : Inverses (non applicable ici directement)
//         // par exemple dans le cas d'une liste add et remove

//     // C : Cross-check avec une autre méthode
//     @Test
//     public void testCrossCheck() {
//         int[] tab = {1, 5, 3};
//         int javaMax = java.util.Arrays.stream(tab).max().getAsInt();
//         assertEquals(javaMax, Utils.maximum(tab));
//     }

//     // E : Errors
//     @Test(expected = AssertionError.class)
//     public void testErrorCondition() {
//         Utils.maximum(null);
//     }

//     // P : Performance est déjà testée dans Time
// }



public class CompteBancaire {
    private double solde;

    public CompteBancaire(double montantInitial) {
        // Précondition : le solde initial doit être ≥ 0
        assert montantInitial >= 0 : "Solde initial négatif interdit";
        solde = montantInitial;

        // Invariant : solde ≥ 0
        assert solde >= 0 : "Invariant violé après construction";
    }

    public void deposer(double montant) {
        // Précondition : on ne peut pas déposer un montant négatif
        assert montant >= 0 : "Montant de dépôt négatif interdit";

        double ancienSolde = solde;
        solde += montant;

        // Postcondition : le solde a bien augmenté
        assert solde == ancienSolde + montant : "Postcondition échouée après dépôt";

        // Invariant : le solde ne doit pas devenir négatif
        assert solde >= 0 : "Invariant violé après dépôt";
    }

    public void retirer(double montant) {
        // Précondition : le montant doit être ≥ 0 et ≤ au solde
        assert montant >= 0 : "Montant négatif interdit";
        assert montant <= solde : "Solde insuffisant";

        double ancienSolde = solde;
        solde -= montant;

        // Postcondition : le solde a bien diminué
        assert solde == ancienSolde - montant : "Postcondition échouée après retrait";

        // Invariant : le solde ne doit pas devenir négatif
        assert solde >= 0 : "Invariant violé après retrait";
    }

    public double getSolde() {
        // Invariant vérifié à chaque accès
        assert solde >= 0 : "Invariant violé : solde négatif détecté";
        return solde;
    }
}



public class Utils {

    /**
     * Retourne l'indice du plus petit élément d’un tableau d'entiers.
     * Précondition : tab.length > 0
     * Invariant de boucle :
     *   - 0 <= i <= tab.length
     *   - tab[minIndex] est le plus petit élément parmi tab[0..i-1]
     * Postcondition :
     *   - tab[minIndex] est le plus petit de tout le tableau
     */
    public static int indiceMinimum(int[] tab) {
        // PRÉCONDITION
        assert tab != null : "Le tableau ne doit pas être null";
        assert tab.length > 0 : "Le tableau doit avoir au moins un élément";

        int minIndex = 0;
        int i = 1;

        // BOUCLE
        while (i < tab.length) {
            // INVARIANTS DE BOUCLE
            assert i >= 1 && i <= tab.length : "Index hors borne";
            for (int j = 0; j < i; j++) {
                assert tab[minIndex] <= tab[j] : "minIndex invalide à l’étape " + i;
            }

            // Corps de boucle : comparer le prochain élément
            if (tab[i] < tab[minIndex]) {
                minIndex = i;
            }

            i++;
        }

        // POSTCONDITION
        for (int j = 0; j < tab.length; j++) {
            assert tab[minIndex] <= tab[j] : "Postcondition échouée : minIndex ne pointe pas le plus petit élément";
        }

        return minIndex;
    }
}




public class Utils {

    /**
     * Calcule la somme des entiers d’un tableau.
     * Préconditions : tableau non null, que des entiers ≥ 0
     * Invariant de boucle : somme accumulée >= 0, i >= 0
     * Postcondition : le résultat est égal à la somme des éléments
     */
    public static int sommePositive(int[] tab) {
        // PRÉCONDITIONS
        assert tab != null : "Le tableau ne doit pas être null";
        for (int val : tab) {
            assert val >= 0 : "Le tableau ne doit contenir que des entiers positifs";
        }

        int somme = 0;
        int i = 0;

        // BOUCLE avec invariants
        while (i < tab.length) {
            // Invariant de boucle : somme accumulée >= 0
            assert somme >= 0 : "Somme partielle invalide";
            assert i >= 0 && i <= tab.length : "Index hors limite";

            somme += tab[i];
            i++;
        }

        // POSTCONDITION
        int verification = 0;
        for (int val : tab) verification += val;
        assert somme == verification : "La somme finale est incorrecte";

        return somme;
    }
}






// [dialloa@vm-dialloa Tests_unitaires_Junit__TP2]$ 
// export CLASSPATH=.:/chemin/vers/junit-4.13.2.jar:/chemin/vers/hamcrest-all-1.3.jar
// [dialloa@vm-dialloa Tests_unitaires_Junit__TP2]$

// [dialloa@vm-dialloa Tests_unitaires_Junit__TP2]$ 
// export CLASSPATH=.:/export/home/info-but24/dialloa/DEV/S2DEV/DEV2.3/junit-4.13.2.jar:/export/home/info-but24/dialloa/DEV/S2DEV/DEV2.3/hamcrest-all-1.3.jar
// [dialloa@vm-dialloa Tests_unitaires_Junit__TP2]$


// java org.junit.runner.JUnitCore nom du fichier