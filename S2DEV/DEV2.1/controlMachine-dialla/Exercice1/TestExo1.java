
public class TestExo1{
    public static void main(String[] args) {
        for(String arg: args){
            // Question 1
            System.out.println(Filtre.afficheMinuscule(arg));
            // Question 2
            System.err.println(Filtre.afficheAutre(arg));
        }
    }
}