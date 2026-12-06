package objects;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
public class Wall extends GameObject {
    
    public Wall(Point2D position,Room room) {
        super(position,room);
    }

    @Override
    public String getName() {
        return "wall";
    }

    @Override
    public int getLayer() {
        return 10;
    }

    public boolean isTransposable(){
        return false;
    }

    @Override 
    public void whenExploded(){ // interacao com a BOMB
        GameObject crackedWall = new CrackedWall(super.getPosition(),super.getRoom());
        super.getRoom().removeObjectRoom(this);
        super.getRoom().addObject(crackedWall);
    }

    @Override 
    public boolean letsPass(MobileObject obj){ // ver se o obj consegue passar a WALL
        return obj.canPassWalls();
    }
}
