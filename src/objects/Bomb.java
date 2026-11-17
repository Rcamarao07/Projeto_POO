package objects;

import java.util.Random;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends MobileObject {
    
    private boolean isTransposable;
    private Point2D position;
    private String direction = "r";

    public Bomb(Point2D position) {
        super(position);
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
        Random rand = new Random();
        position = new Point2D(rand.nextInt(10), rand.nextInt(10));
    }

    public boolean isTransposable(){
        return false;
    }

}
