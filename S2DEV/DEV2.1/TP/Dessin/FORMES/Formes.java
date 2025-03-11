import java.awt.*;
import javax.swing.*;

import org.w3c.dom.Text;

public class Formes{
    public static void main(String[] args){
        //Je cree la fenetre et je definit son layout
        JFrame window =new JFrame();
        GridLayout change_layout = new GridLayout(2, 2);
        window.setLayout(change_layout);


        // On configure la fenetre
		window.setSize(350, 350);
    	window.setLocation(300, 200);
    	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        //Je creer mon composant carre
        Carre mon_carreBleu =new Carre();
        window.add(mon_carreBleu);

        //Je creer mon composant disque
        Disque mon_disque_vert =new Disque();
        window.add(mon_disque_vert);

        //Je creer mon composant texte
        Tex = monTexte =new Tex();
        window.add(monTexte);

        // Je rend la fenetre visible
        window.setVisible(true);

    }
}