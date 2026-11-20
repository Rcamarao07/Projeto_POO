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
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 10;
    }


    @Override
    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); //calcular nova posicao atraves da antiga e do vetor 
        setPosition(next);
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
    
}
