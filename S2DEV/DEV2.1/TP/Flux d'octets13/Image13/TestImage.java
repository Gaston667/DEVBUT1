import javax.swing.*;
import java.awt.*;
public class TestImage {
    public static void main(String[] args) {
        //Je cree la fenetre et je definit son layout
        JFrame window =new JFrame();

        // On configure la fenetre
		window.setSize(768, 1024);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        //Je creer mon composant carre
        Image monImage =new Image(768, 1024);
        window.add(monImage);

        window.setVisible(true);

    }
}
