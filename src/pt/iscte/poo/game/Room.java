package pt.iscte.poo.game;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import objects.*;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Set;

public class Room {

    private final List<GameObject> objects;
    private String roomName;
    private Baba player;
    private Ghost ghost;
    private int rows;
    private int cols;
    private final Map<WordType, Set<WordType>> activeRules = new HashMap<>(); // sujeito -> propriedades ativas (p.e. BOX -> {MOVE, WIN})

    public Room() {
        objects = new ArrayList<>();
    }

    private void setName(String name) {
        roomName = name;
    }

    public String getName() {
        return roomName;
    }

    public void addObject(GameObject obj) {
        objects.add(obj);
        ImageGUI.getInstance().addImage(obj);
    }

    public List<GameObject> getObjects() {
        return objects;
    }

    public static Room readRoom(File f) {
        Room r = new Room();
        r.setName(f.getName());

        try(Scanner sc = new Scanner(f)){
            String reader;

            if(!sc.hasNextLine()){
                return null;
            }
                String tamanhoMapa = sc.nextLine();
                String[] tamanho = tamanhoMapa.split(","); //conseguir tamanho do mapa
                
                int rows=Integer.parseInt(tamanho[1]); //dividir
                int cols=Integer.parseInt(tamanho[0]);
                r.cols=cols;
                r.rows=rows;

                for(int i=0;i<rows;i++){
                    reader= sc.nextLine();
                    for(int j=0;j<cols;j++){ // vai escrever todos os Objetos que sao escritos com caracteres no mapa 
                        Point2D point= new Point2D(j,i);
                        r.addObject(new Dirt(point,r)); 
                        
                        switch (reader.charAt(j)) {
                            case 'X':
                                GameObject wall=new Wall(point,r);
                                r.addObject(wall);
                                break;
                            case 'x':
                                GameObject crackedWall = new CrackedWall(point,r);
                                r.addObject(crackedWall);
                                break;
                            case 'g':
                                GameObject grass= new Grass(point,r);
                                r.addObject(grass);
                                break;
                            case 'H':
                                GameObject hole=new Hole(point,r);
                                r.addObject(hole);
                                break;
                            default:
                                break;
                            }
                    }
                }
                    
                    while (sc.hasNextLine()) { 
                        reader=sc.nextLine().trim();
                        if (reader.isEmpty()){ // trata da linha vazia que ha na segunda parte do mapa
                            continue;
                        }
                        String[] partes = reader.split(","); // parte a string apra conseguir obter o nome e sua posicao
                        Point2D position= new Point2D(Integer.parseInt(partes[1]),Integer.parseInt(partes[2])); // cria o ponto na posicao obtida 
                        switch (partes[0]) { // adiciona todos os Objetos que estao na segunda parte do ficheiro do mapa
                            case "baba":
                                Baba baba=new Baba(position,r,partes[3]);
                                r.addObject(baba);
                                r.player=baba;
                                break;
                            case "rock":
                                GameObject rock=new Rock(position, r);
                                r.addObject(rock);
                                break;
                            case "bomb":
                                GameObject bomb=new Bomb(position,r);
                                r.addObject(bomb);
                                break;
                            case "box":
                                GameObject box= new Box(position,r);
                                r.addObject(box);
                                break;
                            case "flag":
                                GameObject flag=new Flag(position,r);
                                r.addObject(flag);
                                break;
                            case "acid":
                                GameObject acid= new Acid(position, r);
                                r.addObject(acid);
                                break;
                            case "ghost":
                               Ghost ghost = new Ghost(position, r, partes[3]);
                                r.addObject(ghost);
                                r.ghost=ghost;
                                break;
                            case "broto":
                                Broto broto = new Broto(position, r, partes[3]);
                                r.addObject(broto);
                                break;
                            default:
                                WordType wordType = WordType.fromFileName(partes[0]); // qualquer palavra (wordBox, wordRock, ...)
                                if(wordType != null){
                                    r.addObject(new Words(position,r,wordType));
                                }
                                break;
                        }
                    }
                

       
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    return r;
}

    public boolean move(MobileObject obj, Direction d){
        Point2D pos= obj.getPosition().plus(d.asVector()); // obtem a nova posicao
        if(!isInside(pos)){ // se estiver fora da grelha nao mexe
            return false;
        }

        for(GameObject o: getObjectsAtPoint(pos)){
            if(!o.letsPass(obj)){
                if(o instanceof Pushable){
                    Pushable push =(Pushable) o;
                    if (!push.push(d,obj)  ){
                        return false; // nao conseguiu empurrar o que estava a frente
                    }
                }else{
                    return false;
                }
            }
            if(o instanceof Interactable){ // verifica se e um Interactable
                Interactable interact = ((Interactable)o); // cast para utilizar a funcao
                interact.interact(obj);
            }
        }
        obj.move(d);
        return true;
    }

    public List<GameObject> getObjectsAtPoint(Point2D p){
        List<GameObject> objectsInPoint = new ArrayList<>();

        for(GameObject o:objects){
            if(o.getPosition().equals(p)){ // ver que objetos estao naquele ponto exato e adicionar a lista para dar return
                objectsInPoint.add(o);
            }
        }
        return objectsInPoint;
    }
    public boolean isInside(Point2D point){
        return point.getX()>=0 && point.getY()>=0 && point.getX()<cols && point.getY()<rows; // ver e esta dentro dos limites do mapa
    }
    public Baba getPlayer() {
        return player;
    }

    public Ghost getGhost(){
        return ghost;
    }

    public Words getWordAt(Point2D pos){
        List<GameObject> objectsInPoint = getObjectsAtPoint(pos);

        for(GameObject o: objectsInPoint){
            if(o instanceof Words){ // verificar se e word
                return (Words)o; // dar cast para conseguir dar return a uma word
            }
        }
        return null;
    }

    public void checkRules(Point2D subjectPoint, Point2D propertyPoint){
        Words subject = getWordAt(subjectPoint); // ver o sujeito so deve ser box mas meti para ser mais polimorfo o codigo
        Words property = getWordAt(propertyPoint); // ver a propriedade que esta ha frente do IS
        if(subject == null || property == null){ // check
            return;
        }
        if(subject.getWordType().getProperty()==WordProperty.SUBJECT && property.getWordType().getProperty()==WordProperty.PROPERTY){
            activeRules.computeIfAbsent(subject.getWordType(), k -> new HashSet<>()).add(property.getWordType()); // guarda a regra no sujeito certo
        }
    }

    public void updateRules(){
        activeRules.clear();

        for(GameObject o: objects){ 
            if(o instanceof Words){ // ver onde ha objetos words na room
                Words word= (Words) o;  // fazer um cast para conseguir usar as funcoes da classe
                if(( word.getWordType().getProperty()==WordProperty.VERB)){ // verificar se e o IS
                    Point2D pos= word.getPosition(); 
                    checkRules(pos.plus(Direction.LEFT.asVector()),pos.plus(Direction.RIGHT.asVector())); //verificar esqeurda e direita
                    checkRules(pos.plus(Direction.UP.asVector()),pos.plus(Direction.DOWN.asVector())); // cima e baixo
                }
            }
        }
    }

    public boolean hasRule(WordType subject, WordType property){ // verifica se a regra "SUJEITO IS PROPRIEDADE" esta ativa (ROCK IS WIN)
        Set<WordType> properties = activeRules.get(subject); // conjunto de propriedades do sujeito (ou null)
        return properties != null && properties.contains(property); // verificar se a Room atual contem a regra
    }

    public boolean checkWin(){
        Point2D posPlayer= this.getPlayer().getPosition(); 
        List<GameObject> objectsInPosPlayer = this.getObjectsAtPoint(posPlayer);
        
        for(GameObject o : objectsInPosPlayer){ 
            if(o.isGoal()){   // ver se o Objeto e um objetivo
                return true;
            }
        }
        return false;  // nao esta em cima de nenhum objetivo
    }
    

    public boolean hasRuleConflict(){ // ha conflito se algum sujeito for MOVE e ao mesmo tempo STOP ou WIN
        for(Set<WordType> properties : activeRules.values()){ // cada sujeito e verificado separadamente
            if(properties.contains(WordType.MOVE) && (properties.contains(WordType.STOP) || properties.contains(WordType.WIN))){ // se tiver duas regras conflituosas reinicia
                return true;
            }
        }
        return false;
    }
     public void tickAll(){
        for(GameObject o: new ArrayList<>(objects)){ // esta parte do codigo trata a excecao Concurrent Modification pois cria uma arrayList nova igual a objects assim nao estou a modificar objects
            if(o instanceof Tickable && objects.contains(o)){
                Tickable tick= (Tickable)o; // avisa todos os Tickable para dar tick
                tick.tick();
            }
        }
     }
      public void removeObjectRoom(GameObject o){ // remove o Objeto da Room
        objects.remove(o);
        ImageGUI.getInstance().removeImage(o);
      }

      
      public boolean playerOn(WordType property){ // verifica se o Baba esta em cima de algum objeto com a propriedade indicada
        for(GameObject o : getObjectsAtPoint(player.getPosition())){
            if(o.hasProperty(property)){
                return true;
            }
        }
        return false;
      }

      public boolean playerDied(){ // returna se o BABA morreu
        return getPlayer().getPlayerDied();
      }
}