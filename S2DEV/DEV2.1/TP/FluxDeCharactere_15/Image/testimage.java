import javax.swing.JFrame;

public class testimage {
    public static void main(String[] args) {
        Image img =new Image("image.xpm");
        JFrame fen = new JFrame("xmp");
        fen.setSize(200, 200);
        fen.setLocation(500, 500);
        fen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fen.add(img);

        fen.setVisible(true);
    }
}
