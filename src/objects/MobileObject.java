package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class MobileObject extends GameObject {

    
    public MobileObject(Point2D position) {
        super(position);
    }

    public boolean canMove(Direction d,Room room){
        Point2D pos= (getPosition().plus(d.asVector())); //
        for(GameObject object : room.getObjects()){     // ver todos os objetos do Room
            if(object.getPosition().equals(pos)){   // verificar se onde o jogador vai existe um objeto
                if(!object.isTransposable()){
                    return false;
                }    
            }
        }
        return true;
    }
    
    public abstract String getName();
        
    public abstract int getLayer();

    public abstract void move(Direction d);
        

}
