package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;


public abstract class Effect extends GameObject implements Tickable {    // efeito visual temporario fica visivel durante alguns ticks e depois remove-se sozinho

    private final int duration;   // numero de ticks que o efeito dura (1 tick = 0,5 s)
    private int age = 0;          // ticks que ja passaram desde que o efeito apareceu

    public Effect(Point2D position, Room room, int duration) {
        super(position, room);
        this.duration = duration;
    }

    protected int getAge() {
        return age; // permite as subclasses saber em que frame da animacao estao
    }

    @Override
    public boolean isTransposable() {
        return true;
    }

    @Override
    public void tick() { // a cada tick envelhece no ultimo tick remove-se do nivel
        if (age + 1 >= duration) { // (a idade nunca passa de duration-1, para o getName() pedir sempre uma imagem que existe)
            getRoom().removeObjectRoom(this);
        } else {
            age++;
        }
    }

    @Override
    public void whenExploded() {}  // um efeito nao e destruido por explosoes
}
