package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class MobileObject extends GameObject {

    
    public MobileObject(Point2D position,Room room) {
        super(position,room);
    }

    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector());
        setPosition(next);
    }

   
    public boolean canPassWalls(){
        return false;
    }

    public void fallIntoHole(Hole hole){
        super.getRoom().removeObjectRoom(this);
    }

    public void acid(Acid acid){}

    public void reachFlag(){}

    

}
