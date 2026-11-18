package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import java.util.Random;

public class Baba extends MobileObject {

    private String direction = "r";


    public Baba(Point2D position,Room room) {
        super(position,room);
        
    }

    @Override
    public String getName() {
        return "baba-" + direction;
    }

    @Override
    public Point2D getPosition() {
        return super.getPosition();
    }

    @Override
    public int getLayer() {
        return 25;
    }

    public void move(Direction d) {
        Point2D next = getPosition().plus(d.asVector()); //calcular nova posicao atraves da antiga e do vetor 
        setPosition(next);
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
        if(d!="u" || d!="d" || d!="l" || d!="r" ){
            throw new IllegalArgumentException("Illegal Direction");
        }
        this.direction=d;
    }
}
