import java.awt.Point;
import java.util.LinkedList;

public class Vehicule {

    private Point position;
    private LinkedList<Point> trace;

    public Vehicule(int x, int y){
        this.position = new Point(x,y);
        this.trace = new LinkedList<>();
    }

    public void seDeplacerVers(int x, int y){

    }

    public int getPosition(){

    }
    
}
