import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Illumination extends JPanel implements  MouseWheelListener{
    private int niveau = 255;

    public Illumination(){
        super();
        this.addMouseWheelListener(this);
    }

    

    @Override
    protected void paintComponent(Graphics g){
        Color thecouleur =new Color(niveau,niveau,niveau);
        super.paintComponent(g); //permet de netoyer la zone a dessiner
        this.setBackground(thecouleur);
    }


    @Override // --> pas obligatoire
    public void mouseWheelMoved(MouseWheelEvent evenement){
        int nbrclick = evenement.getWheelRotation();
        if(niveau <= 254  && nbrclick > 0){
            niveau+=3;
        }
        if(niveau >= 1 && nbrclick < 0){
            niveau-=3;
        }
        System.out.println(niveau);
        repaint();
    }


}
