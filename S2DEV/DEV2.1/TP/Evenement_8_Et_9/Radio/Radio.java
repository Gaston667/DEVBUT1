import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Radio extends JPanel implements ActionListener{
    // Constructeur
    public Radio(){
        super();
        JRadioButton cyan =new JRadioButton("Cyan");
        this.add(cyan);
        /*
        Nb: -l'ecouteur c'est toujour la classe ou l'objet qui realise l'interface.
                L'ecouteur n'est pas un composant graphique au meme titre que 
                Jpnel ou Jcomponents et autre.
                Tu peux penser à l'écouteur comme étant l'objet ou la classe qui a la méthode pour gérer les événements
                Classe Radio : C'est une classe qui implémente ActionListener, donc elle est un écouteur d'événements.
                Objet Radio : Lorsque tu crées une instance de Radio, cet objet sera celui qui va écouter l'événement (comme un clic)
                et réagir en appelant la méthode actionPerformed lorsque l'événement se produit.
                Dans ta tête, cela pourrait être formulé ainsi :
                "Le bouton cyan a un écouteur d'événements, et cet écouteur, c'est l'objet Radio."
            -Le extends Jpnel nous premet de Factoriser et donc faire la partie frame a part 
        */
        // On ajoute a cyan un ecouteur qui est ici radio(donc le this) car c'est lui la classe ou l'objet qui realise l'interface.
        cyan.addActionListener(this);

        JRadioButton magenta =new JRadioButton("Magenta");
        this.add(magenta);
        magenta.addActionListener(this);

        JRadioButton jaune =new JRadioButton("Jaune");
        this.add(jaune);
        jaune.addActionListener(this);

        // Vue que c'est des JRadioButton un dois les regouper
        ButtonGroup groupeDeBoutton = new ButtonGroup();
        groupeDeBoutton.add(cyan);
        groupeDeBoutton.add(magenta);
        groupeDeBoutton.add(jaune);
    }


    

    /*
     Dans Java, l'interface ActionListener définit un contrat qui dit :
     "Toute classe qui veut écouter les actions sur des composants graphiques
      (comme un bouton) doit implémenter cette méthode actionPerformed."
    */

    // On va realiser l'interface
    @Override
    public void actionPerformed(ActionEvent evenement){
        String action = evenement.getActionCommand();
        if(action  == "Cyan"){
            this.setBackground(Color.CYAN);
        }
        else if(action  == "Magenta"){
            this.setBackground(Color.MAGENTA);
        }
        else if(action  == "Jaune"){
            this.setBackground(Color.YELLOW);
        }
    }
}