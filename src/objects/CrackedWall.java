package objects;

import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends GameObject {

    private boolean IsTransposable;
    public CrackedWall(Point2D position) {
       super(position);
    }

    @Override
    public String getName() {
        return "cracked-wall";
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 10;
    }

    public boolean isTransposable(){
        return true;
    }

   
}
