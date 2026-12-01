package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {
    private Point2D position;
    private final Room room;
    public GameObject(Point2D position,Room room) {
        this.position = position;
        this.room=room;
    }
    
    public abstract String getName();
        
    public abstract int getLayer();

    public Point2D getPosition(){
        return position;
    }
    public void setPosition(Point2D ponto){
        this.position=ponto;
    }
    
    public Room getRoom(){
        return room;
    }

    public abstract boolean isTransposable();

    public boolean isDestructible(){
        return false;
    }

    public void whenExploded(){
        getRoom().removeObjectRoom(this);
    }

    public boolean blocks(MobileObject mover) {
        return isTransposable();
    }

    public boolean isGoal(){
        return false;
    }

    public void touchGhost(){
        
    }

    // palavra-sujeito que representa este objeto nas regras (p.e. Box -> BOX).
    // devolve null se o objeto nao for afetado por regras.
    public WordType getSubject(){
        return null;
    }

    // verifica se a regra "<o meu sujeito> IS property" esta ativa
    public boolean hasProperty(WordType property){
        return getSubject() != null && room.hasRule(getSubject(), property);
    }


    
    

}
