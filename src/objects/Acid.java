package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Acid extends MobileObject implements Pushable,Interactable {

    public Acid(Point2D position,Room room) {
      super(position,room);
    }

    @Override
    public String getName() {
        return "acid";
    }


    @Override
    public int getLayer() {
        return 10;
    }

    @Override 
    public boolean isTransposable(){
        return true;
    }

    @Override
    public boolean push(Direction d, GameObject pusher){
        if(pusher instanceof Baba){
            return false;
        }

       return super.getRoom().move(this, d);
    }

    @Override
    public void interact(MobileObject obj){
        obj.acid(this);
    }
}
