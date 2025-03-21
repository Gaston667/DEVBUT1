import java.awt.*;
import javax.swing.*;

public class Disque extends JComponent {
   int x, y, width, heigth;
   boolean estjaune;

   public Disque(int xi, int yi, int w, int h, boolean i) {
      x = xi;
      y = yi;
      width = w;
      heigth = h;
      estjaune = i;
   }

   protected void dessionons(Graphics var2,int i) {
     Color thecolor=new Color(255,200,1,i*10+150);
     System.out.println(i/100);
      if (estjaune) {
         var2.setColor(thecolor);
      }else{
         var2.setColor(Color.GRAY);
      }
      var2.fillOval(this.x, this.y, this.heigth, this.width);
   }
 }