import java.awt.*;
import javax.swing.*;

public class Test_Plalist_evenement {
    public static void main(String[] args) {
        // Creation de la fenetre
        JFrame windows = new JFrame("Playlist");
        windows.setSize(300, 600);
        windows.setResizable(false);
        windows.setLocation(100, 300);
        windows.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //On ajoute notre volume
        Playlist vol =new Playlist();
        windows.add(vol);

        windows.setVisible(true);
    }
}
