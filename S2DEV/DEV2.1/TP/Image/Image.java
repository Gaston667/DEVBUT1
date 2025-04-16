import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Image extends JComponent{
    private BufferedImage bimg;

    public Image(int w, int h){
        int n=0;
        int r;
        int g;
        int b;
        int m;
        String file = "image.bin";
        // je cree mon buffer Imge
        this.bimg =new BufferedImage(w,h,BufferedImage.TYPE_INT_RGB);

        try {
            FileInputStream fis= new FileInputStream(file);
            DataInputStream dis= new DataInputStream(fis);
            try {
                // j'initialise les couleur pixel par pixel de mon image
                for (int i = 0; i < h; i++) {
                    for (int j = 0; j < w; j++) {
                        m=0;
                        while (m < 3) {
                            r=dis.read();
                            g=dis.read();
                            n += n<<8;
                            m++;
                        }
                        
                    }
                    this.bimg.setRGB(i, j, n);

                }

            } catch (IOException e) {
                System.out.println("Erreur de lecture");
            }
            try {
                dis.close();
            } catch (IOException e) {
                System.out.println("Erreur de femeture");
            }
                        
        } catch (FileNotFoundException e) {
            System.out.println("Erreur d'ouverture du fichier "+file+".");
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
        // maintenant on dessine ce que l'on veut

        secondPinceau.drawImage(this.bimg, 0, 0, this);
    }

}