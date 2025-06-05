import javax.swing.*;
import java.awt.*;
import java.io.*;


public class Polygone extends JComponent {
    private String Infile = "polygone.bin"; // Fichier d'entre
    private String Outfile = "polyxII.bin"; // Fichier d'entre x 2
    private int[] tabx =new int[10];
    private int[] taby =new int[10];

    

    public Polygone(){
        super();
        try {
            FileInputStream cahier= new FileInputStream(this.Infile);
            DataInputStream stylo= new DataInputStream(cahier);
    
            try{
                int i=0;
                while (stylo.available() > 0) {
                    tabx[i] = stylo.readInt()*2;
                    taby[i] = stylo.readInt()*2;
                    if (i == taby.length-1 && stylo.available() > 1) {
                        taby = this.agrandirtableau(taby, taby.length+1);
                    }
                    if (i == tabx.length-1 && stylo.available() > 1) {
                        tabx = this.agrandirtableau(tabx, tabx.length+1);
                    }
                    System.out.println("Point"+i+"= ("+tabx[i]+";"+taby[i]+")");
                    i++;
                }
            }catch (IOException e) {
                System.out.println("Erreur de lecture");
            }try {
                stylo.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
        } catch (FileNotFoundException e) {
            System.out.println("fichier d'entre pas trouver");
        }
        

        // ICI PARIT DE cet EXO ecriture

        try{
            FileOutputStream cahier= new FileOutputStream(this.Outfile);
            DataOutputStream stylo= new DataOutputStream(cahier);
            try{
                int i=0;
                while (i < tabx.length) {
                    stylo.writeInt(tabx[i]);
                    stylo.writeInt(taby[i]);;
                    i++;
                }
            }catch (IOException e) {
                System.out.println("Erreur de lecture");
            }try {
                stylo.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
        } catch (FileNotFoundException e) {
            System.out.println("fichier de sortie pas trouver");
        }
    }
    
    private static int[] agrandirtableau(int[] ancientab, int nouvelletaille){
        if (nouvelletaille <= ancientab.length){
            throw new IllegalArgumentException("La nouvelle taille doit etre superieur à la taille actuelle");
        }

        int[] nouveauTab =new int[nouvelletaille];
        //copie les anciens élément dans le nouveua tab
        for (int i = 0; i < ancientab.length; i++) {
            nouveauTab[i] = ancientab[i];
        }

        return nouveauTab;
    }
    
    
    @Override
    protected void paintComponent(Graphics pinceau){
        super.paintComponent(pinceau); // j'efface la zone
        // obligatoire(recomander) : on crée un nouveau pinceau pour pouvoir le modifier plus tard
        // Pour ne pas melanger les pinceaux
        Graphics MonPinceau = pinceau.create();

        /* obligatoire : si le composant n'est pas censé être transparent 
        ne pas oublier le if this.Opaque() et aussi de nefinir la couleur 
        et de remplir le composant avec la couleur */

        //Maintenant on dessine notre composant
        MonPinceau.setColor(Color.BLUE); // Je donne une couleur au pinceau
        MonPinceau.fillPolygon(tabx, taby, tabx.length);//Je dessine     
    }

            
}