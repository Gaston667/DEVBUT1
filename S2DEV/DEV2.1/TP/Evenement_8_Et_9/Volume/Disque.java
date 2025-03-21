import java.awt.*;
import javax.swing.*;

public class Disque extends JComponent {
   int x = 5;
   int y = 5;
   int width = 90;
   int heigth = 90;

   /*public Disque() {
   }*/

   protected void paintComponent(Graphics var1) {
      Graphics var2 = var1.create();
      var2.setColor(Color.GREEN);
      var2.fillOval(this.x, this.y, this.heigth, this.width);
   }
 }