import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


public class Test_attente_evenement{
	public static void main(String[] args) {
		JFrame windows =new JFrame();
        
        windows.setSize(500, 500);
        windows.setLocation(300, 300);
        windows.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Attente monCercle =new Attente();
        windows.add(monCercle);
        //on noublie pas les ecouteurs (on ajoute qlq qui ecoute windows);
    	windows.addWindowListener(monCercle);

        windows.setVisible(true);
	}
}