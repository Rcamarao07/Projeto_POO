package objects;

import java.util.Random;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends MobileObject implements Pushable {
    
    private boolean isTransposable;
    private Point2D position;
    private String direction = "r";

    public Bomb(Point2D position,Room room) {
        super(position,room);
    }

    @Override
    public String getName() {
        return "bomb-" + direction;
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 20;
    }

    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); //calcular nova posicao atraves da antiga e do vetor 
        setPosition(next);
    }

    public boolean isTransposable(){
        return false;
    }

    public boolean push(Direction d){
        return super.getRoom().move(this,d);
    }

}
