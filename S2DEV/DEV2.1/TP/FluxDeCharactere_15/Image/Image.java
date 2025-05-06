import java.io.*;
import java.awt.image.*;
import javax.swing.*;
import java.awt.*;
public class Image extends JComponent{
    private BufferedImage bimg;
    private int largeur;
    private int hauteur;
    private int nbCouleur; 
    private int nbCharParCouleur;
    public Image(String image){
        String line="";        
        try{
            FileReader fr = new FileReader(image);
            BufferedReader br =new BufferedReader(fr);
            try {
                // Lecture de la troisieme ligne
                for (int i = 0; i < 4; i++) {
                    if (i==3) {
                        line = br.readLine();
                    }else{
                        br.readLine();
                    } 
                }
                String[] linesplit = line.split("\\D+");
                this.largeur = Integer.valueOf(linesplit[1]);
                this.hauteur = Integer.valueOf(linesplit[2]);
                this.nbCouleur = Integer.valueOf(linesplit[3]);
                this.nbCharParCouleur = Integer.valueOf(linesplit[4]);
                
                //Definir les tab
                char[] CharArray =new char[nbCouleur];
                int[] rgbArray =new int[nbCouleur];

                // var util
                int index;
                String couleurHex;

                // je cree mon buffer Imge
                this.bimg =new BufferedImage(this.largeur,this.hauteur,BufferedImage.TYPE_INT_RGB);
                for (int i = 0; i < nbCouleur; i++) {
                    line = br.readLine();
                    CharArray[i] = line.charAt(1);
                    index = line.lastIndexOf("#");
                    couleurHex = line.substring(index+1, index+7);
                    rgbArray[i]= Integer.parseInt(couleurHex, 16);
                }   
                
                //Affichage            
                for (int i = 0; i < CharArray.length; i++) {
                    System.out.println(CharArray[i]+" = "+rgbArray[i]);
                }

                for (int i = 0; i < largeur; i++) {
                    for (int j = 0; j < hauteur; j++) {
                        line = br.readLine();
                        System.out.println(Image.charValue(line.charAt(j), CharArray, rgbArray));
                        //this.bimg.setRGB(j, i, n);
                    }
                }
            } catch (IOException e) {
                System.out.println("Erreur de Lecture");
            }
            try{
                br.close();
            } catch (IOException e) {
                System.out.println("Erreur de fermeture");
            }
        } catch (IOException e) {
            System.out.println("erreur d'ouveture");
        }
    }

    @Override
    protected void paintComponent(Graphics pinceau){
        super.paintComponent(pinceau); //permet de netoyer la zone a dessiner
        this.setBackground(Color.white);

        Graphics secondPinceau = pinceau.create();

        if (this.isOpaque()) {
            // obligatoire : on repeint toute la surface avec la couleur de fond
            //secondPinceau.setColor(this.getBackground());
            //secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        }
        // maintenant on dessine ce que l'on veut ici une image 
        secondPinceau.drawImage(this.bimg, 0, 0, this);
    }

    public static int charValue(char c, char[] tabc, int[] tabrgb){
        for (int i = 0; i < tabc.length; i++) {
            if (c == tabc[i]) {
                return i;
            }
        }
    }
} 