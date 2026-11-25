package objects;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

import pt.iscte.poo.game.Room;

public class HighScores {
    
    private ArrayList<Score> scores = new ArrayList<>();

    public void saveBest(String newScoreString,String file){ 
        if(newScoreString == null || newScoreString.trim().isEmpty()){ // verificar se esta vazia ou nula
            throw new IllegalArgumentException();
        }
        Score  newScore=new Score(newScoreString); // adicionar o novo Score aos scores
        scores.clear(); // para nao duplicar os scores
        scores.add(newScore); // adicionar o novo
        loadScores(file); // adicionar os antigos
        scores.sort((s1,s2)->{ // ordenar os scores primeiro pelos moves e depois pelo tempo demorado
            if(s1.getMoves()!=s2.getMoves()){
                return s1.getMoves()-s2.getMoves();
            }else{
                return s1.getTime()-s2.getTime();
                }
            });
            saveScores("highScores.txt");
    }

    public void loadScores(String file){
        File f= new File(file);
        try (Scanner sc = new Scanner(f)){
            while(sc.hasNextLine()){
                String scoreString = sc.nextLine().trim();
                if(!scoreString.isEmpty()){
                    Score score= new Score(scoreString);
                    scores.add(score);
                }
            }
            sc.close();
        }catch( FileNotFoundException e){
            System.out.println("Ficheiro não encontrado");
        }
    }

    public void saveScores(String file){
        File f= new File(file);
        try(PrintWriter pw = new PrintWriter(f)){
            int min = Math.min(scores.size(),10);
            for(int i=0;i<min;i++){
                pw.println(scores.get(i));
            }
            pw.close();
        }catch(FileNotFoundException e){
            System.out.println("Ficheiro não encontrado");
        }
    }

    public String getTop10() {
        if (scores.isEmpty()) {
            return "Ainda não existem pontuações registadas.";
        }

        String text = "";
        int limit = Math.min(scores.size(), 10);

        for (int i = 0; i < limit; i++) {
            Score s = scores.get(i);
            text += (i + 1) + ". " + s.getName() + " — " + s.getMoves() + " movimentos | " + s.getTime() + "s\n";
        }

        return text;
    }
    
}
