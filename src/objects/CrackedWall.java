package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends GameObject {

    public CrackedWall(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "cracked-wall";
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 10;
    }

    public boolean isTransposable(){
        return true;
    }

   
}
