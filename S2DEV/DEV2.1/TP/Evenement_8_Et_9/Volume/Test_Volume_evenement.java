import java.awt.*;
import javax.swing.*;

public class Test_Volume_evenement {
    public static void main(String[] args) {
        // Creation de la fenetre
        JFrame windows = new JFrame("volume");
        windows.setSize(600, 100);
        windows.setResizable(false);
        windows.setLocation(100, 300);
        windows.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //On ajoute notre volume
        Volume vol =new Volume();
        windows.add(vol);

        windows.setVisible(true);
    }
}
