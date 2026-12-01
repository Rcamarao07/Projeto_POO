package objects;


import java.util.List;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends MobileObject implements Pushable, Tickable {
    
    private static final int BOMB_EXPLODES=10; // numero de ticks ate explodir
    private int tick=0; // contagem de ticks
    private boolean lit=false; // boolean para so o BABA a acender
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
            lit=true; // se o BABA empurrou entao acendeu
        }
        return super.getRoom().move(this,d);
    }

    @Override 
    public void tick(){
       if(!lit){ //verificao para acender a BOMB
        return;
       }
       tick++; // aumentar os ticks
       if(tick>= BOMB_EXPLODES){ // se tiver 10 ou mais ticks explode
            this.explodes();
       }
    }

    public void explodes(){
    
        List<Point2D> removePoints=  this.getPosition().getWideNeighbourhoodPoints(); // lista de pontos nas posicoes adjacentes
        for(Point2D point : removePoints){ 
            List<GameObject> removeObjs= super.getRoom().getObjectsAtPoint(point); // objeto no ponto x
            for(GameObject removal :removeObjs){ // remover ou caso especifico do obj
                removal.whenExploded();
            }
        }      
        super.getRoom().removeObjectRoom(this); // remover a BOMB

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
