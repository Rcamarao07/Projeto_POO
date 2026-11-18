package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Dirt extends GameObject {
    
    public boolean IsTransposable;
    public Dirt(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "dirt";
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
