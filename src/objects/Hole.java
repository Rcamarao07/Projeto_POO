package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Hole extends GameObject implements Interactable {

    
    public Hole(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "hole";
    }


    @Override
    public int getLayer() {
        return 7;
    }
    
    public boolean isTransposable(){
        return true;
    }

    @Override 
    public void interact(GameObject obj){
        if(obj instanceof Baba)
        super.getRoom().getPlayer().setPlayerDied(true);
        if(obj instanceof Box){
        super.getRoom().removeObjectRoom(this);
        super.getRoom().removeObjectRoom(obj);
        }
        

    }

    
}
