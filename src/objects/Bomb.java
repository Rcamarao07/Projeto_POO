package objects;


import java.util.List;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends MobileObject implements Pushable, Tickable {
    
    private final int BOMB_EXPLODES=10;
    private int tick=0;
    private boolean lit=false;
    public Bomb(Point2D position,Room room) {
        super(position,room);
    }

    @Override
    public String getName() {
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
       System.out.println(tick);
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
            
    }

    

}
