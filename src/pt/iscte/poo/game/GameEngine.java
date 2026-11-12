package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;

import objects.Baba;
import objects.Wall;
import objects.GameObject;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class GameEngine implements Observer {

    private static GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";

    private Room currentRoom;
    private int lastTickProcessed = 0;

    private GameEngine() {
        currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY + "/room0.txt"));
        updateGUI();
    }

	public static GameEngine getInstance() {
		return INSTANCE;
	}

    @Override
    public void update(Observed source) {

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();

            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                Direction d = Direction.directionFor(k);

                boolean isPassable=true;
                GameObject player= getPlayer();

                Point2D pos= player.getPosition().plus(d.asVector()); // obter a posicao que o jogador quer ir
                for(ImageTile object : currentRoom.getObjects()){ // ver todos os objetos do Room
                    if(object.getPosition().equals(pos)){ // verificar se onde o jogador vai existe um objeto
                        if(object instanceof Wall){
                            isPassable=false; //verificar se é parede
                            break;
                        }
                    }
                }
                if(isPassable){
                getPlayer().move(d);
                updateGUI();
                }
            
            }
        }
        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
            processTick();
        }
        ImageGUI.getInstance().update();
    }

    private void processTick() {
        lastTickProcessed++;
    }

    public void updateGUI() {
        if (currentRoom != null) {
            ImageGUI.getInstance().clearImages();
            ImageGUI.getInstance().addImages(currentRoom.getObjects());
        }
    }


    public Baba getPlayer() {
        return currentRoom.getPlayer();
    }
}
