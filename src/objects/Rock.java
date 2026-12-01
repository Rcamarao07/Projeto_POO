package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Rock extends MobileObject implements Pushable {

    public Rock(Point2D position,Room room) {
      super(position,room);
    }

    @Override
    public String getName() {
        return "rock";
    }

    @Override
    public int getLayer() {
        return 10;
    }

    @Override
    public WordType getSubject(){
        return WordType.ROCK;
    }

    // com ROCK IS WIN a pedra deixa-se pisar (para o Baba a poder alcancar)
    @Override 
    public boolean isTransposable(){
        return hasProperty(WordType.WIN) && !hasProperty(WordType.STOP);
    }

    // por defeito a pedra e empurravel; com ROCK IS STOP passa a ser uma parede
    @Override
    public boolean push(Direction d, GameObject pusher){
        if(hasProperty(WordType.STOP)){
            return false;
        }
        return super.getRoom().move(this,d);
    }

    // com ROCK IS WIN tocar na pedra ganha o nivel
    @Override
    public boolean isGoal(){
        return hasProperty(WordType.WIN);
    }

    @Override
    public void acid(Acid acid){ // caso especifico com o ACID
        super.getRoom().removeObjectRoom(this);
        super.getRoom().removeObjectRoom(acid);
        super.getRoom().addObject(new RockMelt(acid.getPosition(), super.getRoom())); // animacao da pedra a derreter
    }
}
