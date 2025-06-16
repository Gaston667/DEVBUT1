import java.io.*;

public class Prototype {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage : java Prototype NomClasse");
            return;
        }

        String nomClasse = args[0];
        String nomFichier = nomClasse + ".java";
        String contenu = "public class " + nomClasse + " {\n"
                       + "    public static void main(String[] args) {\n"
                       + "        System.out.println(\"Classe " + nomClasse + " compilée avec succès !\");\n"
                       + "    }\n"
                       + "}";

        int tentatives = 0;
        boolean succes = false;

        while (tentatives < 3 && !succes) {
            try (FileWriter fw = new FileWriter(nomFichier)) {
                fw.write(contenu);
                succes = true;
                System.out.println("Fichier " + nomFichier + " créé avec succès.");
            } catch (IOException e) {
                tentatives++;
                System.err.println("Erreur d'écriture dans le fichier (tentative " + tentatives + ") : " + e.getMessage());
                if (tentatives == 3) {
                    System.err.println("Échec après 3 tentatives. Abandon.");
                }
                try {
                    Thread.sleep(500); // Pause avant de réessayer
                } catch (InterruptedException ie) {
                    // Ignore
                }
            }
        }
    }
}
