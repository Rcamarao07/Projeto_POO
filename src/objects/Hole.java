package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Hole extends GameObject {

    
    public Hole(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "hole";
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 5;
    }
    
    public boolean isTransposable(){
        return true;
    }
}
