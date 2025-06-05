import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.event.*;
import javax.swing.JPanel;

public class CasePanel extends JPanel {
    private Color couleur = Color.blue;
    private Runnable action = null;
    private boolean clique = true;

    public CasePanel(){        
        super();
        //this.addMouseListener(this);
        this.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e) {
                if (action != null && clique) {
                    action.run();
                }
            }
        });
    }


    public void cliquable(boolean value, Runnable action){
        this.action = action;
        this.clique = value;
        setCursor(value ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR):Cursor.getDefaultCursor());
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(this.couleur);
        g.fillRect(0, 0, getWidth(), getHeight());

    }
}
