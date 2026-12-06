package objects;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class HighScores {
    
    private final ArrayList<Score> scores = new ArrayList<>();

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
        File f= new File(file); // criar o ficheiro
        try (Scanner sc = new Scanner(f)){
            
            while(sc.hasNextLine()){  //  verificacao
                String scoreString = sc.nextLine().trim(); //nova linha sem espacos no final
                if(!scoreString.isEmpty()){ // verificacao
                    Score score= new Score(scoreString); // cria o SCORE
                    scores.add(score);  // adiciona
                }
            }
        }catch( FileNotFoundException e){ // excecao do ficheiro
            System.out.println("Ficheiro nao encontrado");
        }
    }

    public void saveScores(String file){
        File f= new File(file); // cria o ficheiro
        try(PrintWriter pw = new PrintWriter(f)){
            int min = Math.min(scores.size(),10); // verifica o minimo entre o tamanho do scores(ArrayList de Scores) e 10(Caso base)
            
            for(int i=0;i<min;i++){
                pw.println(scores.get(i)); // imprimir no ficheiro
            }
            
        }catch(FileNotFoundException e){ //excecao do ficheiro
            System.out.println("Ficheiro nao encontrado");
        }
    }

    public String getTop10() {
        if (scores.isEmpty()) { // verificacao
            return "Ainda nao existem pontuacoes registadas.";
        }
        String text = ""; // criacao de String para depois adicionar coisas
        int limit = Math.min(scores.size(), 10); // verifica o minimo entre o tamanho do scores(ArrayList de Scores) e 10(Caso base)

        for (int i = 0; i < limit; i++) { // ver ate ao limite
            Score s = scores.get(i); // retirar o score
            text += (i + 1) + ". " + s.getName() + " - " + s.getMoves() + " movimentos | " + s.getTime() + "s\n"; // acrescentar ao text para depois devolver tudo
        }

        return text;
    }
    
}
