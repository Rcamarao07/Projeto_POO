package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class Fixed extends GameObject{

    private Point2D position;
    private boolean isTransposable;
        
    public Fixed(Point2D position,boolean isTransposable) {
        super(position);
        this.isTransposable=isTransposable;
    }

    public abstract String getName();
        
    public abstract int getLayer();

    

}
