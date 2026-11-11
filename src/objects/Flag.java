package objects;

import pt.iscte.poo.utils.Point2D;

public class Flag extends GameObject{

    public Flag(Point2D position) {
       super(position);
    }

    @Override
    public String getName() {
        return "flag";
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 5;
    }

}
