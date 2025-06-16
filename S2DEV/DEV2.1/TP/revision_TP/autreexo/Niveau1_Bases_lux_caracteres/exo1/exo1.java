/* Lire un fichier texte caractère par caractère

Lis un fichier texte (input.txt) caractère par caractère et affiche le contenu à l’écran.

Utilise : FileReader

Compétence : Boucle while avec read()

*/


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class exo1 {

    public static void main(String[] args) {
        final String FICHIER = "input.txt";

    //     try {
    //         FileReader fr= new FileReader(FICHIER);
    //         BufferedReader br =new BufferedReader(fr);
    //         try {
    //             while (br.read() != -1) {
    //                 String Ligne = br.readLine();
    //                 System.err.println(Ligne);
    //             }
    //             try {
    //                 br.close();
    //                 fr.close();
    //             } catch (IOException e) {
    //                 System.out.println("Erreur de fermeture");
    //             }
                
    //         } catch (Exception e) {
    //             System.out.println("Erreur de flux ");
    //         }

    //     } catch (IOException e) {
    //         System.out.println("Erreur d'ouverture");
    //     }
        try {
            FileReader fr= new FileReader(FICHIER);
            try {
                int caractere; // int car reand renvoi le caratere sous la forme d'un int 
                while ((caractere = fr.read()) != -1) {
                    System.err.print((char) caractere); // du coup je dois caster
                }
                fr.close();
            } catch (IOException e) {
                System.out.println("Erreur lors de la lecture : " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ouverture : " + e.getMessage());
        }
       



    
}