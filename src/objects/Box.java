package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Box extends MobileObject implements Pushable{
    
    public Box(Point2D position,Room room) {
      super(position,room);
    }

    @Override
    public String getName() {
        return "box";
    }


    @Override
    public int getLayer() {
        return 10;
    }

    @Override 
    public boolean isTransposable(){
        if(super.getRoom().hasRule(WordType.STOP) || super.getRoom().hasRule(WordType.MOVE)){
            return false;
        }
        return true;
    }

    @Override
    public boolean push(Direction d, GameObject pusher){
        if(super.getRoom().hasRule(WordType.STOP) ){
            return false;
        }
        if(super.getRoom().hasRule(WordType.MOVE)){
           return super.getRoom().move(this, d);
        }
        return false;
    }

    @Override 
    public void fallIntoHole(Hole hole){
        super.getRoom().removeObjectRoom(hole);
        super.getRoom().removeObjectRoom(this);
    }

    @Override
    public boolean isGoal(){
        return super.getRoom().hasRule(WordType.WIN);
    }

    
    
}
