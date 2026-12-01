package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Rock extends MobileObject implements Pushable {

    public Rock(Point2D position,Room room) {
      super(position,room);
    }

    @Override
    public String getName() {
        return "rock";
    }

    @Override
    public int getLayer() {
        return 10;
    }

    @Override 
    public boolean isTransposable(){
        return false;
    }

    @Override
    public boolean push(Direction d, GameObject pusher){
        return super.getRoom().move(this,d);
    }

    @Override
    public void acid(Acid acid){ // Caso especifico com o ACID
        super.getRoom().removeObjectRoom(this);
        super.getRoom().removeObjectRoom(acid);
    }
}
