package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Box extends MobileObject{
    
   
    public Box(Point2D position) {
       super(position);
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
        
    }

    @Override 
    public boolean isTransposable(){
        return false;
    }
    
}
