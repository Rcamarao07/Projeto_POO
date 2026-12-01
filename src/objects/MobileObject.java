package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class MobileObject extends GameObject {

    
    public MobileObject(Point2D position,Room room) {
        super(position,room);
    }

    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); // Caso base para tudo o que se move
        setPosition(next);
    }

   
    public boolean canPassWalls(){
        return false; // Para verificar se passa ou nao por paredes
    }

    public void fallIntoHole(Hole hole){
        super.getRoom().removeObjectRoom(this); // Caso geral da interacao com o HOLE
    }

    public void acid(Acid acid){} // Caso geral com o ACID

    public void reachFlag(){} // Caso geral com a FLAG

    

}
