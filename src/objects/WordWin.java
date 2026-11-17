package objects;

import pt.iscte.poo.utils.Point2D;

public class WordWin extends GameObject {

    public WordWin(Point2D position) {
       super(position);
    }

    @Override
    public String getName() {
        return "word-win";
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
