package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Broto extends MobileObject implements Interactable, Tickable {

    private String direction;
    private int tick=0;

    public Broto(Point2D position,Room room,String direction) {
        super(position,room);
        setDirection(direction);
    }

    @Override
    public String getName() {
        return "broto-" + direction;
    }


    @Override
    public int getLayer() {
        return 25;
    }

    public void move(Direction d) {
        turn(d);
        super.move(d);   // o MobileObject trata do movimento
    }

    public void turn(Direction d){
        switch (d) {  // switch para conseguir mudar o sprite do GHOST
            case UP:    
            this.direction= "u";
            break;
            case DOWN:  
            this.direction= "d";
            break;
            case LEFT: 
            this.direction= "l";
            break;
            default:    
            this.direction= "r";
            break;
        }
    }
    public boolean isTransposable(){
        return true;
    }

    public void setDirection(String d){
        if(!d.equals("u") && !d.equals("d") && !d.equals("l") && !d.equals("r")){ // para quando a direcao e lida a partir de uma String
            throw new IllegalArgumentException("Illegal Direction");
        }
        this.direction=d;
    }

    @Override 
    public void tick(){
        Direction d;
       if(tick%2==0){
        double r = Math.random();
        if(r<0.25){
            d= Direction.UP;
        }
        else if(r>=0.25 && r<0.5){
            d=Direction.LEFT;
        }
        else if(r>=0.5 && r<0.75){
            d=Direction.RIGHT;
        }
        else if(r>=0.75 && r<1){
            d=Direction.DOWN;
        }else
            d=Direction.UP;
        super.getRoom().move(this,d);
       }
       tick++;
    }


    @Override 
    public void whenExploded(){
       super.getRoom().removeObjectRoom(this); 
    }

    @Override
    public boolean canPassWalls(){ 
        return false;
    }

    @Override 
    public void interact(MobileObject obj){ 
        obj.touchBroto();
    }
    

    



}
