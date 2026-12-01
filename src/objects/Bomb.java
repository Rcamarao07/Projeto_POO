package objects;


import java.util.List;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends MobileObject implements Pushable, Tickable {
    
    private static final int BOMB_EXPLODES=10;
    private int tick=0;
    private boolean lit=false;
    public Bomb(Point2D position,Room room) {
        super(position,room);
    }

    // a bomba pisca: alterna entre "bomb" e "bomb-lit" a cada tick
    @Override
    public String getName() {
        if (lit && tick % 2 == 1) {
            return "bomb-lit";
        }
        return "bomb";
    }

    @Override
    public int getLayer() {
        return 20;
    }

    public boolean isTransposable(){
        return false;
    }

    @Override 
    public boolean push(Direction d,GameObject pusher){
        if(pusher instanceof Baba){
            lit=true;
        }
        return super.getRoom().move(this,d);
    }

    @Override 
    public void tick(){
       if(!lit){
        return;
       }
       tick++;
       if(tick>= BOMB_EXPLODES){
            explodes();
       }
    }

    public void explodes(){
    
        List<Point2D> removePoints=  this.getPosition().getWideNeighbourhoodPoints();
        for(Point2D point : removePoints){
            List<GameObject> removeObjs= super.getRoom().getObjectsAtPoint(point);
            for(GameObject removal :removeObjs){
                removal.whenExploded();
            }
        }      
        super.getRoom().removeObjectRoom(this);

        // efeito visual: uma explosao na casa da bomba e em cada vizinha
        List<Point2D> explosionPoints = this.getPosition().getWideNeighbourhoodPoints();
        explosionPoints.add(this.getPosition());
        for(Point2D point : explosionPoints){
            if(super.getRoom().isInside(point)){
                super.getRoom().addObject(new Explosion(point, super.getRoom()));
            }
        }
    }

    

}
