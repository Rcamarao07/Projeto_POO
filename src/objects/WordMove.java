package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class WordMove extends MobileObject implements Pushable {

    public WordMove(Point2D position,Room room) {
       super(position,room);
    }

    @Override
    public String getName() {
        return "word-move";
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
        return false;
    }

    @Override
    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); //calcular nova posicao atraves da antiga e do vetor 
        setPosition(next);
    }
    
    @Override
    public boolean push(Direction d){
        return super.getRoom().move(this,d);
    }

    
    

}
