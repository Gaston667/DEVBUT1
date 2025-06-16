/*4. Copier un fichier texte (caractère par caractère)

    Crée un programme qui copie le fichier source.txt dans copie.txt.

    Utilise : FileReader et FileWriter

    Compétence : Lecture et écriture caractère par caractère. */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class exo4 {
    public static void main(String[] args) {
        try{
            final String SOURCE = "../exo1/input.txt";
            final String COPIE = "copie.txt";

            // initialisation des classe outils
            FileReader fr =new FileReader(SOURCE);
            FileWriter fw =new FileWriter(COPIE);

            try {
                int caractere;
                while ((caractere = fr.read()) != -1) {
                    fw.write(caractere);
                }
                fr.close();
                fw.close();
            } catch (IOException e) {
                System.out.println("Erreur d'ecriture : " + e.getMessage());
            }
        }catch (IOException  e){
            System.out.println("Erreur d'ouverture : " + e.getMessage());
        }

    }
}
