import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Graphique extends JFrame{
    private Plateau plateau;
    private CasePanel[][] panels;

    public Graphique(){
        super("Trainée");
        this.plateau =new Plateau();
        this.panels =new CasePanel[plateau.getTAILLE()][plateau.getTAILLE()];

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        JPanel panelDuPlateau =new JPanel(new GridLayout(10, 10));
        for (int i = 0; i < panels.length; i++) {
            for (int j = 0; j < panels.length; j++) {
                CasePanel cp =new CasePanel();
                this.panels[i][j] = cp;
                panelDuPlateau.add(cp);               
            }
        }

        this.setContentPane(panelDuPlateau); // meme chose que un Jpanel 
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        this.mattreAjour();
    }


    public void mattreAjour(){
        for (int i = 0; i < panels.length; i++) {
            for (int j = 0; j < panels.length; j++) {
                Case c = plateau.getCase(i, j);
                CasePanel cp = panels[i][j];

                if (c.is) {
                    
                }
            }
        }
    }
}
