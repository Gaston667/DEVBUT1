public class Palindrome{
    public static  boolean ispalindrome(String str){
        // Normalisation de la chaine avec des majuscule et on eleve les espaces;
        str = str.toLowerCase().replace("\\s+", "");

        // On inverse la chaine 
       String reverse = new StringBuilder(str).reverse().toString().toLowerCase();

        return str.equals(reverse);
    }

    public static void main(String[] args) {
        System.out.println(ispalindrome("radar")); // true
        System.out.println(ispalindrome("Java")); // false
        System.out.println(ispalindrome("A Santa at NASA")); // true (avec espaces supprimés)
    }
}