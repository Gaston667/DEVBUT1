import java.awt.*;
import javax.swing.*;

public class Compteur {
    public static void main(String[] args) {
        
        JFrame fen =new JFrame();

        fen.setResizable(true);
        fen.setLocation(150, 80);
        fen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fen.setSize(280, 350);
        
        JButton btop =new JButton("\u25B2");
        btop.setPreferredSize(new Dimension(50, 20)); // largeur, hauteur
        
        JPanel panelTop =new JPanel();
        FlowLayout mgr=new FlowLayout(FlowLayout.CENTER);
        panelTop.setLayout(mgr);
        
        panelTop.add(btop);
        
        ImageIcon img =new ImageIcon("./6.png");
        JLabel imglLabel =new JLabel(img, JLabel.CENTER);
        imglLabel.setVerticalAlignment(JLabel.CENTER);

        JButton bbotom =new JButton("\u25BC");
        bbotom.setPreferredSize(new Dimension(50, 20)); // largeur, hauteur

        JPanel panelBas =new JPanel();
        FlowLayout mgr2=new FlowLayout(FlowLayout.CENTER);
        panelBas.setLayout(mgr2);
        
        panelBas.add(bbotom);

        fen.add(panelTop, BorderLayout.NORTH);
        fen.add(imglLabel, BorderLayout.CENTER);
        fen.add(panelBas, BorderLayout.SOUTH);
        
        fen.setVisible(true);
    }
}
