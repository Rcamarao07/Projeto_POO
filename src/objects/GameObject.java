package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {
    private Point2D position;
    private Room room;
    public GameObject(Point2D position,Room room) {
        this.position = position;
        this.room=room;
    }
    
    public abstract String getName();
        
    public abstract int getLayer();

    public Point2D getPosition(){
        return position;
    }
    public void setPosition(Point2D ponto){
        this.position=ponto;
    }
    
    public Room getRoom(){
        return room;
    }

    public abstract boolean isTransposable();

    public boolean isDestructible(){
        return false;
    }

    public void whenExploded(){
        getRoom().removeObjectRoom(this); // Caso geral com a interacao com a BOMB
    }

    public boolean blocks(MobileObject mover) {
        return isTransposable(); // Caso geral para a verificao se e passavel
    }

    public boolean isGoal(){
        return false; // Caso geral
    }

    public void touchGhost(){ // Caso geral
        
    }


    
    

}
