package objects;

import pt.iscte.poo.utils.Point2D;

public class Grass extends GameObject{

    private boolean IsTransposable;
    public Grass(Point2D position) {
       super(position);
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
