import javax.swing.*;
import java.awt.*;

public class Img extends JComponent {
    
    private Image cercle;

    public Img(){
        super();
        this.cercle = Toolkit.getDefaultToolkit().getImage("./cercles.png");
    }

    @Override
    public void paintComponent(Graphics p){
        Graphics le_p = p.create();

        le_p.drawImage(this.cercle,0, 0, this);

    }
}
