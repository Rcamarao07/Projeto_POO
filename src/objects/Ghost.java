package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends MobileObject implements Interactable  {

    private String direction;

    public Ghost(Point2D position,Room room,String direction) {
        super(position,room);
        setDirection(direction);
    }

    @Override
    public String getName() {
        return "ghost-" + direction;
    }


    @Override
    public int getLayer() {
        return 25;
    }

    public void move(Direction d) {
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
        if(!d.equals("u") && !d.equals("d") && !d.equals("l") && !d.equals("r")){ // Para quando a direcao e lida a partir de uma String
            throw new IllegalArgumentException("Illegal Direction");
        }
        this.direction=d;
    }

    @Override 
    public void whenExploded(){
       super.getRoom().removeObjectRoom(this); // Interacao GHOST BOMB
    }

    @Override
    public boolean canPassWalls(){ // Porque pode passar paredes
        return true;
    }

    @Override 
    public void reachFlag(){
        super.getRoom().getPlayer().setPlayerDied(true); // Caso especifico quando toca na FLAG
    }

    @Override 
    public void interact(MobileObject obj){ // Interact do GHOST
        obj.touchGhost();
    }

}

