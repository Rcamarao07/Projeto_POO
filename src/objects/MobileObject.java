package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class MobileObject extends GameObject {

    
    public MobileObject(Point2D position,Room room) {
        super(position,room);
    }

    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); // caso base para tudo o que se move
        setPosition(next);
    }

   
    public boolean canPassWalls(){
        return false; // para verificar se passa ou nao por paredes
    }

    public void fallIntoHole(Hole hole){
        super.getRoom().removeObjectRoom(this); // caso geral da interacao com o HOLE
    }

    public void acid(Acid acid){} // caso geral com o ACID

    public void reachFlag(){} // caso geral com a FLAG

    public void touchBroto(){}

}
