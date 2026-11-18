package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Grass extends GameObject{

    private boolean IsTransposable;
    public Grass(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "grass";
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 10;
    }

    @Override 
    public boolean isTransposable(){
        return true;
    }

}
