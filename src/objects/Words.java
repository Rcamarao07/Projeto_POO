package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Words extends MobileObject implements Pushable {

    private final WordType word;
    public Words(Point2D position,Room room,WordType word) {
        this.word=word;
       super(position,room);
    }

    @Override
    public String getName() {
        return word.getWord();
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 5;
    }

    public boolean isTransposable(){
        return false;
    }

    public WordType getWordType(){
        return word;
    }

    public String getWordImageName(){
        return word.getWord();
    }

    @Override
    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); //calcular nova posicao atraves da antiga e do vetor 
        setPosition(next);
    }

    @Override
    public boolean push(Direction d,GameObject pusher){
        if(pusher instanceof Words){
            return false;
        }
        return super.getRoom().move(this,d);
    }


}
