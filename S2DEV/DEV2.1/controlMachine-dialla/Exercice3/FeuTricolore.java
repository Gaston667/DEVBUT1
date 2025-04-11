import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class FeuTricolore extends JPanel implements MouseListener{
    private Cercle[] tabDecercle =new Cercle[3];
    private Cercle alumee = null;
    // Constructeur
    public FeuTricolore(){
        super();
        //this.addMouseListener(this);
        GridLayout gestionnaire = new GridLayout(3, 0);
        this.setLayout(gestionnaire);
        for (int i = 0; i < 3; i++) {
            Cercle m=new Cercle(5, 5, 90, 90, i, true);
            m.addMouseListener(this); // on ajoute a m un ecouteur( de type mouselistner qui est this(le panel))
            this.add(m);
            tabDecercle[i] = m; // On garde le label en mémoire
        }
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if(source instanceof Cercle){
            Cercle clique = (Cercle) source; //on fait un cast
            clique.setestAllumee(true);
            for(Cercle c: tabDecercle){
                if(c!=clique){
                    c.setestAllumee(false);
                }
            }
        }repaint();
        System.out.println("me");
    }

    @Override
    public void mouseEntered(MouseEvent e) {        
    }
    @Override
    public void mouseExited(MouseEvent e) {      
    }
    @Override
    public void mousePressed(MouseEvent e) {
    }
    @Override
    public void mouseReleased(MouseEvent e) {
    }
    
}
