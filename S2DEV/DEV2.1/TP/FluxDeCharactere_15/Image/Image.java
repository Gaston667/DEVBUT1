import java.io.*;
import java.awt.image.*;
import javax.swing.*;
import java.awt.*;
public class Image extends JComponent{
    public BufferedImage bimg;
    public int largeur;
    public int hauteur;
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

                line = br.readLine();
                for (int i = 1; i < hauteur; i++) {
                    line = br.readLine();
                    System.out.println(line);
                    for (int j = 0; j < largeur; j++) {
                        //System.out.println(Image.charValue(line.charAt(i), CharArray, rgbArray));
                        this.bimg.setRGB(j, i, Image.charValue(line.charAt(j), CharArray, rgbArray));
                        this.bimg = Image.tailleAugment(bimg, hauteur*2, largeur*2);
                    }
                }

                // pour dipluquer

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
        int res=0;
        for (int i = 0; i < tabc.length; i++) {
            if (c == tabc[i]) {
                res = tabrgb[i];
            }
        }   
        return res;    
    }

    public static BufferedImage tailleAugment(BufferedImage buf, int hauteur_cible, int largeur_cilbe){
        BufferedImage newimage =new BufferedImage(largeur_cilbe, hauteur_cible, BufferedImage.TYPE_INT_RGB); 
        Graphics2D g= newimage.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(buf, 0, 0, largeur_cilbe, hauteur_cible, null);
        g.dispose();
        return newimage;
    }
}