package pt.iscte.poo.game;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import objects.*;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Room {

    private List<GameObject> objects;
    private String roomName;
    private Baba player;
    private int rows;
    private int cols;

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
                    for(int j=0;j<cols;j++){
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
                        if (reader.isEmpty()){
                            continue;
                        }
                        String[] partes = reader.split(",");
                        Point2D position= new Point2D(Integer.parseInt(partes[1]),Integer.parseInt(partes[2]));
                        switch (partes[0]) {
                            case "baba":
                                Baba baba=new Baba(position,r);
                                r.addObject(baba);
                                r.player=baba;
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
                            case "wordBox":
                                GameObject wordBox =new WordBox(position,r);
                                r.addObject(wordBox);
                                break;
                            case "wordIs":
                                GameObject wordIs = new WordIs(position,r);
                                r.addObject(wordIs);
                                break;
                            case "wordWin":
                                GameObject wordWin=new WordWin(position,r);
                                r.addObject(wordWin);
                                break;
                            case "wordStop":
                                GameObject wordStop = new WordStop(position,r);
                                r.addObject(wordStop);
                                break;
                            case "wordMove":
                                GameObject wordMove = new WordMove(position,r);
                                r.addObject(wordMove);
                                break;
                            default:
                                break;
                        }
                    }
                

       
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    return r;
}

    public boolean move(MobileObject obj, Direction d){
        Point2D pos= obj.getPosition().plus(d.asVector());
        if(!isInside(pos)){
            return false;
        }

        for(GameObject o: getObjectsAtPoint(pos)){
            if(!o.isTransposable()){
                if(o instanceof Pushable){
                    if(!((Pushable)o).push(d)){
                        return false; // Não conseguiu empurrar o que estava a frente
                    }
                }else{
                    return false;
                }
            }
        }
        obj.move(d);
        return true;
    }

    public List<GameObject> getObjectsAtPoint(Point2D p){
        List<GameObject> objectsInPoint = new ArrayList<>();
        for(GameObject o:objects){
            if(o.getPosition().equals(p)){
                objectsInPoint.add(o);
            }
        }
        return objectsInPoint;
    }
    public boolean isInside(Point2D point){
        return point.getX()>=0 && point.getY()>=0 && point.getX()<cols && point.getY()<rows;
    }
    public Baba getPlayer() {
        return player;
    }
}