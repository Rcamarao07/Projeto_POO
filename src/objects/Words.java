package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Words extends MobileObject implements Pushable {

    private final WordType word; // Para guardar o WordType
    public Words(Point2D position,Room room,WordType word) { 
        super(position,room);
        this.word=word;
    }

    @Override
    public String getName() {
        return word.getWord();
    }

    @Override
    public int getLayer() {
        return 15;
    }

    public boolean isTransposable(){
        return false;
    }

    public WordType getWordType(){
        return word;
    }

    @Override
    public boolean push(Direction d,GameObject pusher){
        if(pusher instanceof Words){ // Uma WORD nao pode empurrar outra WORD
            return false;
        }
        return super.getRoom().move(this,d);
    }


}
