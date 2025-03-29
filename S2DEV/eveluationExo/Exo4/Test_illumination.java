import javax.swing.JFrame;

public class Test_illumination {
    public static void main(String[] args) {
        JFrame fen = new JFrame();

        fen.setResizable(false);
        fen.setSize(500, 500);
        fen.setLocation(100, 100);
        fen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
        Illumination illu =new Illumination();
        fen.add(illu);

        fen.setVisible(true);
    }
    
}
