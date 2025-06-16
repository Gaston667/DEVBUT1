
import javax.swing.*;
import java.awt.*;

public class DeclinaisonsFenetre extends JFrame {

    public DeclinaisonsFenetre() {
        super("Declinaisons");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 300);
        setLocationRelativeTo(null);

        // Grille 2x2 pour les 4 composants
        setLayout(new GridLayout(2, 2));

        // Ajouter 4 composants avec différentes couleurs de fond et de triangle
        add(new TriangleComponent(Color.CYAN, Color.MAGENTA));
        add(new TriangleComponent(Color.PINK, Color.YELLOW));
        add(new TriangleComponent(Color.MAGENTA, Color.CYAN));
        add(new TriangleComponent(Color.YELLOW, Color.BLUE));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DeclinaisonsFenetre f = new DeclinaisonsFenetre();
            f.setVisible(true);
        });
    }
}

// Composant qui dessine un triangle coloré centré sur un fond coloré
class TriangleComponent extends JComponent {

    private final Color backgroundColor;
    private final Color triangleColor;
    private final int triangleSize = 60; // taille du triangle

    public TriangleComponent(Color bg, Color tri) {
        this.backgroundColor = bg;
        this.triangleColor = tri;
        setPreferredSize(new Dimension(100, 100));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Fond
        g.setColor(backgroundColor);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Coordonnées centrées pour le triangle
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // Triangle équilatéral pointant vers la droite (forme approximative)
        int halfSize = triangleSize / 2;

        int[] xPoints = {
            centerX - halfSize,
            centerX - halfSize,
            centerX + halfSize
        };
        int[] yPoints = {
            centerY - halfSize,
            centerY + halfSize,
            centerY
        };

        g.setColor(triangleColor);
        g.fillPolygon(xPoints, yPoints, 3);
    }
}
