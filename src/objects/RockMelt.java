package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

// animacao da pedra a ser derretida pelo acido: 3 frames, um por tick
public class RockMelt extends Effect {

    public RockMelt(Point2D position, Room room) {
        super(position, room, 3);
    }

    // frame 1, 2 e 3: a pedra fica verde e vai derretendo ate ser uma poca
    @Override
    public String getName() {
        return "rock-melt-" + (getAge() + 1);
    }

    @Override
    public int getLayer() {
        return 8;   // acima do chao, abaixo do Baba
    }

    // enquanto a pedra esta a derreter, ninguem pode passar por aqui
    @Override
    public boolean isTransposable() {
        return false;
    }
}
