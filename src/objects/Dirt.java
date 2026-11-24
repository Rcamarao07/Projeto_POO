package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

public class Dirt extends GameObject {

    public Dirt(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "dirt";
    }


    @Override
    public int getLayer() {
        return 5;
    }

    public boolean isTransposable(){
        return true;
    }

    @Override
    public boolean isDestructible(){
        return true;
    }

    @Override 
    public void whenExploded(){
        
    }

    



}
