import java.awt.*;
import javax.swing.*;

public class Cercle extends JComponent {
   int x, y, width, heigth;
   private boolean estAllume = false; //je linitialise a false

   private Color couleur;

   public Cercle(int xi, int yi, int w, int h, int co, boolean a) {
      x = xi;
      y = yi;
      width = w;
      heigth = h;
      estAllume = a;
      if (co == 0) {
         couleur = Color.RED;
      }else if (co == 1) {
         couleur = Color.ORANGE;
      }else if (co == 2) {
         couleur = Color.GREEN;
      }
   }

   protected void dessionons(Graphics var2,boolean estAllume) {
      if (estAllume) {
         var2.setColor(couleur);
      }else{
         var2.setColor(Color.BLACK);
      }
      var2.fillOval(this.x, this.y, this.heigth, this.width);
   }

   @Override
    protected void paintComponent(Graphics pinceau){
        super.paintComponent(pinceau); //permet de netoyer la zone a dessiner
    	// obligatoire(recomander) : on crée un nouveau pinceau pour pouvoir le modifier plus tard
        // Pour ne pas melanger les pinceau
    	Graphics MonPinceau = pinceau.create();
      dessionons(MonPinceau, estAllume);
   }

   public void setestAllumee(boolean a){
      this.estAllume=a;
   }
 }