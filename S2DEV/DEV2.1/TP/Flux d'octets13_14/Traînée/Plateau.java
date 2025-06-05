import java.io.Serializable;
import java.awt.*;
public class Plateau implements Serializable {

    private static final int TAILLE = 10;

    private Case[][] cases;
    private Vehicule vehicule;

    public Plateau(){
        cases =new Case[TAILLE][TAILLE];
        for (int i = 0; i < cases.length; i++) {
            for (int j = 0; j < cases.length; j++) {
                cases[i][j] = new Case(i, j)
            }
        }
        vehicule =new Vehicule(0,0);
        mettreAJourAffichage();
    }

    public Case getCase(int x, int y){
        x = (x + TAILLE)%TAILLE;
        y = (y + TAILLE)%TAILLE;
        return cases[y][x];
    }

    public Vehicule getVehicule(){
        return vehicule;
    }

    public void daplacerVehicule(int x, int y){
        vehicule.seDeplacerVers((x + TAILLE)%TAILLE, (y + TAILLE)%TAILLE);
        this.mettreAJourAffichage();
    }

    public void mettreAJourAffichage(){
        for (int i = 0; i < cases.length; i++) {
            for (int j = 0; j < cases.length; j++) {
                cases[i][j].setTrace(false);
                cases[i][j].setVehicule(false);
            }
        }

        // Marquer le vehicule
        Point pos = vehicule.getPosition();
        getCase(pos.x, pox.y).setVehicule(true);

        // Marquage de la trainée 
        for (Point p : vehicule.getTrace()) {
            getCase(p.x, p.y).setTrace(true);
        }
    }

    public int getTAILLE() {
        return TAILLE;
    }


}