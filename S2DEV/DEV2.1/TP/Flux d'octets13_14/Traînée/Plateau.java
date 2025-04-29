import java.awt.*;
import javax.swing.*;

public class Plateau{
    public static void main(String[] args){
        //Je cree la fenetre et je definit son layout
        JFrame window =new JFrame();
        GridLayout change_layout = new GridLayout(10, 10);
        window.setLayout(change_layout);


        // On configure la fenetre
		window.setSize(400, 400);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        //Je creer mes composants carre
        for (int i = 0; i < 100; i++) {
            Case mon_carreBleu =new Case();
            mon_carreBleu.setBackground(Color.BLUE);
            window.add(mon_carreBleu);
        }
       
        // Je rend la fenetre visible
        window.setVisible(true);

    }
}