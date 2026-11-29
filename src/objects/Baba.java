package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Baba extends MobileObject {

    private String direction;
    private boolean playerDied;

    public Baba(Point2D position,Room room,String direction) {
        super(position,room);
        setDirection(direction);
    }

    @Override
    public String getName() {
        return "baba-" + direction;
    }


    @Override
    public int getLayer() {
        return 25;
    }

    public void move(Direction d) {
        super.move(d);   // o MobileObject trata do movimento
    }

    public void turn(Direction d){
        switch (d) {  // switch para conseguir mudar o sprite do baba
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
        return false;
    }

    public void setDirection(String d){
        if(!d.equals("u") && !d.equals("d") && !d.equals("l") && !d.equals("r")){
            throw new IllegalArgumentException("Illegal Direction");
        }
        this.direction=d;
    }

    @Override 
    public void whenExploded(){
        setPlayerDied(true);
    }

    public boolean getPlayerDied(){
        return this.playerDied;
    }
    public void setPlayerDied(boolean set){
        this.playerDied=set;
    }

    @Override
    public void fallIntoHole(Hole hole){
        setPlayerDied(true);
    }

    @Override
    public void acid(Acid acid){
        setPlayerDied(true);
    }

    @Override 
    public void touchGhost(){
        setPlayerDied(true);
    }

}
