package pt.iscte.poo.game;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import objects.*;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Room {

    private List<GameObject> objects;
    private String roomName;
    private Baba player;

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
               
                
                for(int i=0;i<cols;i++){ //preencher o chão todo
                    for(int j=0;j<rows;j++){
                        GameObject dirt= new Dirt(new Point2D(i,j));
                        r.addObject(dirt);
                    }
                }
                int j=0;
                while(sc.hasNextLine()){
                    reader= sc.nextLine().trim();

                    for(int i =0;i<reader.length();i++){
                        switch (reader.charAt(i)) {
                            case 'X':
                                GameObject wall=new Wall(new Point2D(i,j));
                                r.addObject(wall);
                                break;
                            case 'x':
                                GameObject crackedWall = new CrackedWall(new Point2D(i,j));
                                r.addObject(crackedWall);
                                break;
                            case 'g':
                                GameObject grass= new Grass(new Point2D(i,j));
                                r.addObject(grass);
                                break;
                            case 'H':
                                GameObject hole=new Hole(new Point2D(i,j));
                                r.addObject(hole);
                                break;
                            default:
                                break;
                        }
                    
                    }
                    j++;
                    if(reader.isEmpty()){
                        break;
                    }
                }   
                    
                    while (sc.hasNextLine()) {
                        reader=sc.nextLine().trim();
                        if(reader.isEmpty()){
                            break;
                        }
                        String[] partes = reader.split(",");
                        Point2D position = new Point2D(Integer.parseInt(partes[1]),Integer.parseInt(partes[2]));
                        switch (partes[0]) {
                            case "baba":
                                Baba baba=new Baba(position);
                                r.addObject(baba);
                                r.player=baba;
                                break;
                            case "bomb":
                                GameObject bomb=new Bomb(position);
                                r.addObject(bomb);
                                break;
                            case "box":
                                GameObject box= new Box(position);
                                r.addObject(box);
                                break;
                            case "flag":
                                GameObject flag=new Flag(position);
                                r.addObject(flag);
                                break;
                            case "wordBox":
                                GameObject wordBox =new WordBox(position);
                                r.addObject(wordBox);
                                break;
                            case "wordIs":
                                GameObject wordIs = new WordIs(position);
                                r.addObject(wordIs);
                                break;
                            case "wordWin":
                                GameObject wordWin=new WordWin(position);
                                r.addObject(wordWin);
                                break;
                            case "wordStop":
                                GameObject wordStop = new WordStop(position);
                                r.addObject(wordStop);
                                break;
                            case "wordMove":
                                GameObject wordMove = new WordMove(position);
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

    public Baba getPlayer() {
        return player;
    }
}