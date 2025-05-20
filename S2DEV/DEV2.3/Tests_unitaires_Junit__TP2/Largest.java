public class Largest {
    /**
    * Return the largest element in a list.
    *
    * @param list A list of integers
    * @return The largest number in the given list
    */
    public static int largest(int[] list) {

        if (list.length == 0) {
            throw new IllegalArgumentException("Tableau Vide");
        }

        int index, max=Integer.MIN_VALUE;  // Il etait a max_integer du coup ça causais probleme car le max prenait la plus grand valeur par defaut

        // On parcours le tableau
        for (index = 0; index < list.length; index++) {
            // Si l'ement a l'index i est plus grand le max actuelle alors le i devient le max
            if (list[index] > max) {
                max = list[index];
            }
        }
        // Quand on fini de parcourir le tableau on renvoie le max
        return max;
    }
}
