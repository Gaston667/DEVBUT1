public class Filtre {

    /*
        Cette classe permet d'appliquer un type de filtre avec ses deux methods
        affcicheMinuscule pour capturer les caractère en minuscule
        et afficheAutre qui cature tout type de caractère hors minuscule
     
        Elle est utiliser dans TestExo1 qui contient le main
    */

    // Question 1
    public static String afficheMinuscule(String arg){
        String res="";
        // arg.toCharArray() transforme ta String en tableau de caractères (char[]). 
        // car c pas possible de faire une boucle enumerative sur les string de façon direct
        for( char c : arg.toCharArray()){
            if (Character.isLowerCase(c)) {
                res+=c;
            }
        }

        return res;
    }

    // Question 2
    public static String afficheAutre(String arg){
        String res="";
        // arg.toCharArray() transforme ta String en tableau de caractères (char[]). 
        // car c pas possible de faire une boucle enumerative sur les string de façon direct
        for( char c : arg.toCharArray()){
            if (!Character.isLowerCase(c)) {
                res+=c;
            }
        }

        return res;
    }
}