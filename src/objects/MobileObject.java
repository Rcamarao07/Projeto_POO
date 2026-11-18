package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class MobileObject extends GameObject {

    
    public MobileObject(Point2D position,Room room) {
        super(position,room);
    }

    
    public abstract String getName();
        
    public abstract int getLayer();

    public abstract void move(Direction d);
        

}
