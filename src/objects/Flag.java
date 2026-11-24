package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.*;

public class Flag extends MobileObject{

    public Flag(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "flag";
    }

    @Override
    public int getLayer() {
        return 15;
    }

    @Override 
    public void move(Direction d){

    }
    
    public boolean isTransposable(){
        return true;
    }

    


}
