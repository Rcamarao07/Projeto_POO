package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.net.Socket;

import objects.*;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {

    private static final GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";

    private Room currentRoom;
    private int lastTickProcessed = 0;
    private int moves = 0;
    private int level = 0;              // numero do nivel atual
    private boolean gameOver = false;   // true quando ja nao ha mais niveis
    private HighScores highScores=new HighScores();
    private int guest=0;

    private GameEngine() {
        loadLevel(0);   // o jogo comeca sempre no nivel 0
    }
	public static GameEngine getInstance() {
		return INSTANCE;
	}

    private boolean loadLevel(int n) {
        File f = new File(ROOMS_DIRECTORY + "/room" + n + ".txt");  // carrega o nivel n a partir do ficheiro rooms/roomN.txt
        if (!f.exists()) { // devolve false se o ficheiro nao existir (ou seja, acabaram os niveis).
            return false;
        }
        currentRoom = Room.readRoom(f);
        updateGUI();   // apaga as imagens do nivel antigo e mostra as do novo
        ImageGUI.getInstance().setStatusMessage("Nivel " + level + " | Moves: " + moves);
        return true;
    }

    @Override
    public void update(Observed source) {

        if (gameOver) {
            return;   // o jogo acabou, ignora teclas e ticks
        }

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();
            if (k == KeyEvent.VK_R) {   // tecla r: reinicia o nivel atual
                loadLevel(level);
            }
            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                Direction d = Direction.directionFor(k); 
                Baba player= getPlayer(); //instanciar o Baba
                Ghost ghost= getGhost();
                player.turn(d);
                if (currentRoom.move(player, d)) {  // so conta se o Baba se mexeu mesmo
                    if(ghost!=null){
                        ghost.turn(d.opposite());
                        currentRoom.move(ghost, d.opposite());
                    }
                    moves++;                           // soma 1
                    ImageGUI.getInstance().setStatusMessage("Nivel " + level + " | Moves: " + moves);
                }
                
            }
        }
        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
            processTick();
        }
        currentRoom.updateRules();
        if (currentRoom.hasRuleConflict()) {   // regras contraditorias (MOVE+STOP ou MOVE+WIN)
            loadLevel(level);                  // reinicia o nivel
            ImageGUI.getInstance().setStatusMessage("Regras em conflito! Nivel reiniciado");
        }
        if (!gameOver && currentRoom.checkWin()) {
            level++;
            if (!loadLevel(level)) {   // tenta carregar o proximo nivel
                gameOver = true;           // nao ha mais niveis
                ImageGUI.getInstance().setStatusMessage("Fim do jogo! Total de movimentos: " + moves);
                handleGameWin();
            }
        }
        ImageGUI.getInstance().update();
        if(currentRoom.playerDied()){
            ImageGUI.getInstance().setStatusMessage("Jogador morreu! Nível reiniciado");
            levelRestart();
        }
    }

    private void processTick() {
        lastTickProcessed++;
        currentRoom.tickAll();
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

    public Ghost getGhost(){
        return currentRoom.getGhost();
    }

    public void levelRestart(){
        loadLevel(level);
    }

    public void handleGameWin(){
        String playerName= ImageGUI.getInstance().askUser("Parabéns!! Insira o seu nome:");
        if(playerName == null || playerName.trim().isEmpty()){
            playerName= "Guest" + guest++;
        }else{
            playerName=playerName.trim();
        }
        int time = lastTickProcessed/2;
        String score= playerName + ";" + moves + ";" + time;
        this.highScores.saveBest(score,"highScores.txt");
        ImageGUI.getInstance().showMessage("Top 10 High Scores", this.highScores.getTop10());
        ImageGUI.getInstance().dispose();
    }
}
