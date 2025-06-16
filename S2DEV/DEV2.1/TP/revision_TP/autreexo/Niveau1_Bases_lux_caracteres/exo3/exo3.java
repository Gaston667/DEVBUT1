/*3. Lire un fichier ligne par ligne avec buffer

    Lis un fichier ligne par ligne et affiche chaque ligne précédée de son numéro.

    Utilise : BufferedReader

    Compétence : readLine()*/
    import java.io.*;
public class exo3 {
    public static void main(String[] args) {
        try{
            final String FICHIER = "../exo1/input.txt";
            FileReader fr= new FileReader(FICHIER);
            BufferedReader br =new BufferedReader(fr);
            try {
                String line;
                int indice = 0;
                while ((line = br.readLine()) != null) {
                    indice++;
                    System.out.println(indice+ "-> " +line);
                    
                }
                try {
                    br.close();
                    fr.close();
                } catch (IOException e) {
                    System.out.println("Erreur de fermeture");
                }
                
            } catch (Exception e) {
                System.out.println("Erreur de flux ");
            }
        }catch (IOException e) {
            System.out.println("Erreur d'ouverture");
        }
    }
    
}
