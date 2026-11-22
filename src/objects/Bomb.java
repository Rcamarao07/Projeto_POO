package objects;


import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends MobileObject implements Pushable {

    public Bomb(Point2D position,Room room) {
        super(position,room);
    }

    @Override
    public String getName() {
        return "bomb";
    }

    @Override
    public int getLayer() {
        return 20;
    }

    public boolean isTransposable(){
        return false;
    }

    public boolean push(Direction d,GameObject pusher){
        return super.getRoom().move(this,d);
    }

}
