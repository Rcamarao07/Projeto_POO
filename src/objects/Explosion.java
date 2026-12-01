package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

// explosao criada quando uma bomba rebenta (dura 2 ticks)
public class Explosion extends Effect {

    public Explosion(Point2D position, Room room) {
        super(position, room, 2);
    }

    @Override
    public String getName() {
        return "explosion";
    }

    @Override
    public int getLayer() {
        return 30;   // por cima de tudo
    }
}
