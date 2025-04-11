import javax.swing.*;
import java.awt.*;

public class Test_Fond_evenement{
    public static void main(String[] args) {
        try{ //  j'ai ratouté ça pour pouvoir compiler car c'est une exception a attrapper 
            UIManager.setLookAndFeel("toto");
        }catch(ClassNotFoundException JFe) {
            System.out.println("Erreur for toto");
        }catch(InstantiationException IE){
            System.out.println("Erreur");
        }catch(IllegalAccessException ile){
            System.out.println("Erreur");
        }catch(UnsupportedLookAndFeelException e){
            System.out.println("Erreur");
        }catch(ClassCastException ce){
            System.out.println("Erreur For javax.swing.JFrame");
        }

       /* Je constate que l'interface est plus fluide. Mias si on remplace la chaine de chaine de charactère 
        javax.swing.JFrame ou toto les bouton retourne a leur etat par defaut.
       */

       

        JFrame windows =new JFrame();
        
        windows.setSize(500, 500);
        windows.setLocation(600, 300);
        windows.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Je creer mon JPANEL qui contient mes trois JButton
        Fond fond =new Fond();
        windows.add(fond);

        windows.setVisible(true);
    }
}
