/*2. Écrire une phrase dans un fichier texte

    Demande une phrase à l’utilisateur et écris-la dans un fichier output.txt.

    Utilise : FileWriter

    Compétence : Écriture simple avec write()
*/
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class exo2 {
    public static void main(String[] args) {
        String phrase ="";
        // Partie deamnde read
        InputStreamReader isr =new InputStreamReader(System.in);
        BufferedReader br =new BufferedReader(isr);
        try{
            phrase = br.readLine();
            br.close();
        }catch(IOException e){
            System.out.println("erreur de lecture: " + e.getMessage());
        }
        
        // Partie ecriture savegarde
        try{
            final String FICHIER = "output.txt";
            FileWriter fw =new FileWriter(FICHIER);
            try{
                fw.write(phrase);
                fw.write("\n");
                fw.close();
            }catch(IOException e){
                System.out.println("erreur d'ecriture: " + e.getMessage());
            }
        }catch (Exception e) {
            System.out.println("Erreur lors de l'ouverture : " + e.getMessage());
        }
        
    }
    
}