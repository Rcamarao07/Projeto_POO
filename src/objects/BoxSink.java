package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

// animacao da Box a afundar no buraco: 3 frames, um por tick
public class BoxSink extends Effect {

    public BoxSink(Point2D position, Room room) {
        super(position, room, 3);
    }

    // frame 1, 2 e 3: a caixa vai ficando mais pequena e escura
    @Override
    public String getName() {
        return "box-sink-" + (getAge() + 1);
    }

    @Override
    public int getLayer() {
        return 8;   // acima do chao, abaixo do Baba
    }

    // enquanto a caixa esta a afundar, ninguem pode passar por aqui
    @Override
    public boolean isTransposable() {
        return false;
    }
}
