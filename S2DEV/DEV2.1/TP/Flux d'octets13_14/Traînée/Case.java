import java.io.Serializable;


public class Case implements Serializable{    

    private int x;
    private int y;
    private boolean isVehicule;
    private boolean isTrace;



    public Case(int x, int y){
        this.x = x;
        this.y = y;
        this.isVehicule = false;
        this.isTrace = false;
    }   

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public boolean isTrace(){
        return this.isTrace;
    }

    public boolean isVehicule(){
        return this.isVehicule;
    }

    public void setTrace(boolean trace){
        this.isTrace = trace;
    }
    public void setVehicule(boolean vehicule){
        this.isVehicule = vehicule;
    }       
}




/*
    super();  
        //this.setPreferredSize(new Dimension(40, 40));
        this.setBackground(Color.BLUE);
        //this.setBorderPainted(false);

// Événements souris
    @Override
    public void mouseClicked(MouseEvent e) {  
        Object src = e.getSource();
        Case c = (Case) src;
        c.setBackground(Color.RED);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // rien à faire ici pour l'instant
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // rien à faire ici pour l'instant
    }    */