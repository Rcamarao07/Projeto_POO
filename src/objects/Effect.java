package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;

// efeito visual temporario (explosao, caixa a cair no buraco, ...).
// fica visivel durante alguns ticks e depois remove-se sozinho.
// nao bloqueia ninguem e nao interage com os outros objetos.
public abstract class Effect extends GameObject implements Tickable {

    private final int duration;   // numero de ticks que o efeito dura (1 tick = 0,5 s)
    private int age = 0;          // ticks que ja passaram desde que o efeito apareceu

    public Effect(Point2D position, Room room, int duration) {
        super(position, room);
        this.duration = duration;
    }

    // permite as subclasses saber em que frame da animacao estao
    protected int getAge() {
        return age;
    }

    @Override
    public boolean isTransposable() {
        return true;
    }

    // a cada tick envelhece; no ultimo tick remove-se do nivel
    // (a idade nunca passa de duration-1, para o getName() pedir sempre uma imagem que existe)
    @Override
    public void tick() {
        if (age + 1 >= duration) {
            getRoom().removeObjectRoom(this);
        } else {
            age++;
        }
    }

    // um efeito nao e destruido por explosoes
    @Override
    public void whenExploded() {
    }
}
