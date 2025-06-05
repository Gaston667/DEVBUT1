import javax.swing.*;

public class Test {
    public static void main(String[] args) {
        // Creation de la fenetre
        JFrame windows = new JFrame("Playlist");
        windows.setSize(120, 400);
        windows.setResizable(false);
        windows.setLocation(100, 100);
        windows.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FeuTricolore feu =new FeuTricolore();
        windows.add(feu);

        windows.setVisible(true);
    }
}