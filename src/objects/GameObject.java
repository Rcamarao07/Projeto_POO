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

    public void whenExploded(){
        getRoom().removeObjectRoom(this); // caso geral com a interacao com a BOMB
    }

    public boolean letsPass(MobileObject mover) {
        return isTransposable(); // caso geral para a verificao se e passavel
    }

    public boolean isGoal(){
        return false; // caso geral
    }

    public void touchGhost(){ // caso geral
        
    }

    public boolean canLightBomb(){
        return false; // por defeito empurrar uma bomba nao a acende
    }
    public boolean canPushWords(){
        return true; // por defeito qualquer objeto pode empurrar palavras
    }

    public WordType getSubject(){ // palavra-sujeito que representa este objeto nas regras (p.e. Box -> BOX).
        return null; // devolve null se o objeto nao for afetado por regras.
    }

    public boolean hasProperty(WordType property){ // verifica se a regra "<o meu sujeito> IS property" esta ativa
        return getSubject() != null && room.hasRule(getSubject(), property);
    }


    
    

}
