package objects;

import pt.iscte.poo.utils.Point2D;

public class WordMove extends GameObject {

    public WordMove(Point2D position) {
       super(position);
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

}
