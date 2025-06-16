import javax.swing.*;
import java.awt.*;

public class AcharnementFenetre extends JFrame {

    public AcharnementFenetre() {
        super("Fenêtre tenace");
        this.setSize(300, 200);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Empêche la fermeture immédiate

        // Ajout du gestionnaire d’événements personnalisé
        this.addWindowListener(new FermeApresTroisClics(this));

        // Contenu simple (peu importe le contenu)
        JLabel label = new JLabel("Clique 3 fois sur la croix pour fermer.", SwingConstants.CENTER);
        this.add(label, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AcharnementFenetre fenetre = new AcharnementFenetre();
            fenetre.setVisible(true);
        });
    }
}
