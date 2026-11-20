package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Rock extends MobileObject implements Pushable {

    public Rock(Point2D position,Room room) {
      super(position,room);
    }

    @Override
    public String getName() {
        return "rock";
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
        return false;
    }

    @Override
    public boolean push(Direction d, GameObject pusher){
        return super.getRoom().move(this,d);
    }
}
