import javax.swing.*;
import java.awt.*;

public class Test_Fond_evenement{
    public static void main(String[] args) {
        JFrame windows =new JFrame();
        
        windows.setSize(500, 500);
        windows.setLocation(600, 300);
        windows.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Je creer mon JPANEL qui contient mes trois JButton
        Fond fond =new Fond();
        windows.add(fond);

        windows.setVisible(true);
    }
}
