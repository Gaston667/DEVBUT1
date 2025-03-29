public class Filtre {

    public static  String methodeDeClasse(String arg){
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
}
