package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Box extends MobileObject implements Pushable{
    
    public Box(Point2D position,Room room) {
      super(position,room);
    }

    @Override
    public String getName() {
        return "box";
    }


    @Override
    public int getLayer() {
        return 10;
    }

    @Override
    public WordType getSubject(){
        return WordType.BOX;
    }

    @Override 
    public boolean isTransposable(){
        if(hasProperty(WordType.STOP) || hasProperty(WordType.MOVE)){ // verifica as regras para ver se da para passar por dentro da BOX
            return false;
        }
        return true;
    }

    @Override
    public boolean push(Direction d, GameObject pusher){
        if(hasProperty(WordType.MOVE)){ // se tiver a rule pode empurrar
           return super.getRoom().move(this, d);
        }
        return false;
    }

    @Override 
    public void fallIntoHole(Hole hole){ // interacao especifica para o HOLE
        super.getRoom().removeObjectRoom(hole);
        super.getRoom().removeObjectRoom(this);
        super.getRoom().addObject(new BoxSink(hole.getPosition(), super.getRoom())); // animacao da caixa a afundar
    }

    @Override
    public boolean isGoal(){
        return hasProperty(WordType.WIN); // para verificar se da para ganhar pela BOX
    }

    
    
}
