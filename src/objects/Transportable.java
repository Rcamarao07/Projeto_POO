package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class Transportable extends GameObject {

    private Point2D position;
    
    public Transportable(Point2D position) {
        super(position);
    }

    public abstract String getName();
        
    public abstract int getLayer();

    public void move(Direction d){
        
    }

}
