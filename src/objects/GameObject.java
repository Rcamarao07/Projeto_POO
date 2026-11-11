package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {
    private Point2D position;
    public GameObject(Point2D position) {
        this.position = position;
    }
    
    public String getName() {
        return this.getClass().getSimpleName();
    }
    public Point2D getPosition(){
        return position;
    }


}
