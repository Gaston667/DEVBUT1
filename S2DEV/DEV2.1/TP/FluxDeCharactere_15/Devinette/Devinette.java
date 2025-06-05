import java.io.*;
import java.util.*;
// By PELLEL
public class Devinette {
    public static void main(String[] args) {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br =new BufferedReader(isr);
        Random aleatoire =new Random();
        int adeviner = 1 + aleatoire.nextInt(99);
        try {
            int tantative = 0;
            int input;
            while ((tantative < 5) ) {
                tantative++;
                input = Integer.valueOf(br.readLine());
                if (input < adeviner) {
                    System.out.println("+");
                }else if (input > adeviner) {
                    System.out.println("-");
                }else if (input == adeviner){
                    System.out.println("Bravo!");
                    tantative = 5;
                }
            }
        System.out.println("Perdu: Le nombre est: "+adeviner);

        } catch (IOException e) {
            System.out.println("erreur de lecture ");
        }
    }
}