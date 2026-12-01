package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;

import objects.*;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {

    private static final GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";
    private static final String MENU_FILE = ROOMS_DIRECTORY + "/menu.txt";

    // texto mostrado quando o jogador toca numa Box com BOX IS RULES
    private static final String RULES_TEXT =
        "OBJETIVO\n" +
        "  Chegar a bandeira, ou tocar num objeto que seja WIN.\n\n" +
        "CONTROLOS\n" +
        "  Setas: mover o Baba      R: reiniciar o nivel\n\n" +
        "PALAVRAS\n" +
        "  Forma frases SUJEITO IS PROPRIEDADE (da esquerda para a direita\n" +
        "  ou de cima para baixo), empurrando as palavras.\n" +
        "  BOX / ROCK IS MOVE  - o objeto pode ser empurrado\n" +
        "  BOX / ROCK IS STOP  - o objeto bloqueia como uma parede\n" +
        "  BOX / ROCK IS WIN   - tocar no objeto ganha o nivel\n" +
        "  MOVE + STOP ou MOVE + WIN no mesmo objeto reinicia o nivel.\n\n" +
        "OBJETOS\n" +
        "  Pedra    - empurra-se\n" +
        "  Buraco   - o Baba morre; uma Box empurrada para dentro tapa-o\n" +
        "  Bomba    - empurrada pelo Baba acende e explode pouco depois\n" +
        "  Acido    - o Baba morre; uma pedra empurrada para cima destroi-o\n" +
        "  Fantasma - anda sempre ao contrario do Baba e atravessa paredes.\n" +
        "             Tocar-lhe mata. Se ele chegar a bandeira, tambem perdes!\n\n" +
        "MENU\n" +
        "  Forma BOX IS PLAY e toca na Box para comecar.";

    private Room currentRoom;
    private int lastTickProcessed = 0;
    private int startTick = 0;           // tick em que o jogo comecou (o tempo no menu nao conta)
    private int moves = 0;
    private int level = 0;               // numero do nivel atual
    private boolean inMenu = true;       // true enquanto o jogador esta no menu
    private boolean gameOver = false;    // true quando ja nao ha mais niveis
    private final HighScores highScores=new HighScores();

    private GameEngine() {
        loadMenu();   // o jogo comeca sempre no menu
    }

	public static GameEngine getInstance() {
		return INSTANCE;
	}

    // carrega o menu interativo (rooms/menu.txt)
    private void loadMenu() {
        inMenu = true;
        currentRoom = Room.readRoom(new File(MENU_FILE));
        updateGUI();
        ImageGUI.getInstance().setStatusMessage("MENU | Toca na Box: BOX IS RULES = regras, BOX IS PLAY = jogar");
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

    // sai do menu e comeca o jogo no nivel 0
    private void startGame() {
        inMenu = false;
        level = 0;
        moves = 0;
        startTick = lastTickProcessed;
        loadLevel(level);
    }

    @Override
    public void update(Observed source) {

        if (gameOver) {
            return;   // o jogo acabou, ignora teclas e ticks
        }

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();
            if (k == KeyEvent.VK_R) {   // tecla r: reinicia o nivel atual (ou o menu)
                levelRestart();
            }
            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                Direction d = Direction.directionFor(k); 
                Baba player= getPlayer(); //instanciar o Baba
                Ghost ghost= getGhost();
                player.turn(d);
                if (currentRoom.move(player, d)) {  // so conta se o Baba se mexeu mesmo
                    if(ghost!=null){
                        ghost.turn(d.opposite()); // o GHOST mexe-se ao contrario
                        currentRoom.move(ghost, d.opposite());
                    }
                    currentRoom.updateRules();
                    if (inMenu) {
                        handleMenu();
                    } else {
                        moves++; // soma 1 aos movimentos
                        ImageGUI.getInstance().setStatusMessage("Nivel " + level + " | Moves: " + moves);
                    }
                }
                
            }
        }
        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
            processTick();
        }
        currentRoom.updateRules();
        if (currentRoom.hasRuleConflict()) {   // regras contraditorias (MOVE+STOP ou MOVE+WIN)
            levelRestart();                    // reinicia o nivel
            ImageGUI.getInstance().setStatusMessage("Regras em conflito! Nivel reiniciado");
        }
        if (!inMenu && currentRoom.checkWin()) {
            level++;
            if (!loadLevel(level)) {   // tenta carregar o proximo nivel
                gameOver = true;           // nao ha mais niveis
                ImageGUI.getInstance().setStatusMessage("Fim do jogo! Total de movimentos: " + moves);
                handleGameWin();
            }
        }
        ImageGUI.getInstance().update();
        if(currentRoom.playerDied()){
            levelRestart();
            ImageGUI.getInstance().setStatusMessage("Jogador morreu! Nivel reiniciado");
        }
    }

    // no menu: tocar numa Box com PLAY comeca o jogo, com RULES mostra as regras
    private void handleMenu() {
        if (currentRoom.playerOn(WordType.PLAY)) {
            startGame();
        } else if (currentRoom.playerOn(WordType.RULES)) {
            ImageGUI.getInstance().showMessage("Regras do jogo", RULES_TEXT);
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

    // reinicia o nivel atual (ou o menu, se o jogador ainda estiver no menu)
    public void levelRestart(){
        if (inMenu) {
            loadMenu();
        } else {
            loadLevel(level); // da restart no ultimo level guardado
        }
    }

    public void handleGameWin(){
        String playerName= ImageGUI.getInstance().askUser("Parabens! Insira o seu nome:"); // pedir ao USER o seu nome para guardar
        if(playerName == null || playerName.trim().isEmpty()){ // se o nome estiver vazio escreve Guest
            playerName= "Guest";
        }else{
            playerName=playerName.trim(); // escreve o nome sem espacos
        }
        int time = (lastTickProcessed - startTick)/2; // um tick sao 0,5 segundos; so conta o tempo desde que saiu do menu
        String score= playerName + ";" + moves + ";" + time;
        this.highScores.saveBest(score,"highScores.txt"); // dar Save ao Score no ficheiro
        ImageGUI.getInstance().showMessage("Top 10 High Scores", this.highScores.getTop10()); // mostrar a mensagem na tela
        //ImageGUI.getInstance().dispose(); // retirar a tela do Jogo (Nao fecha o Jogo, apenas remove o ecra)
        this.startNewGame();
        

    }

    private void startNewGame() { // utilizado para reiniciar o jogo quando se ganha (volta ao menu)
        moves = 0;
        level = 0;
        gameOver = false;
        loadMenu(); // o startTick e marcado quando o jogador sair do menu (startGame)
    }
}
