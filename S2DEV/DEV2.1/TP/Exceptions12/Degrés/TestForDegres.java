import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TestForDegres{
	public static void main(String[] args) {

		// On creer notre objet fenetre 
		JFrame window = new JFrame("Convertiseur");

        window.setLocation(450, 250);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// Evenement de ferneture
        window.setSize(275, 300);
        window.setResizable(false);

        Dimension tailefixe =new Dimension(275,300);
        Degres D =new Degres();
        D.setPreferredSize(tailefixe);
        D.setMaximumSize(tailefixe);
        D.setMinimumSize(tailefixe);
        D.setBorder(new EmptyBorder(70, 0, 0, 10));
        D.setBackground(Color.ORANGE);
        window.add(D, BorderLayout.CENTER);

        window.setVisible(true);
    }
}
