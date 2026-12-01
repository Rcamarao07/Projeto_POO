package objects;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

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
        File f= new File(file); // Criar o ficheiro
        try (Scanner sc = new Scanner(f)){
            while(sc.hasNextLine()){  //  Verificacao
                String scoreString = sc.nextLine().trim(); //Nova linha sem espacos no final
                if(!scoreString.isEmpty()){ // Verificacao
                    Score score= new Score(scoreString); // Cria o SCORE
                    scores.add(score);  // Adiciona
                }
            }
            sc.close();
        }catch( FileNotFoundException e){ // Excecao do ficheiro
            System.out.println("Ficheiro não encontrado");
        }
    }

    public void saveScores(String file){
        File f= new File(file); // Cria o ficheiro
        try(PrintWriter pw = new PrintWriter(f)){
            int min = Math.min(scores.size(),10); // Verifica o minimo entre o tamanho do scores(ArrayList de Scores) e 10(Caso base)
            for(int i=0;i<min;i++){
                pw.println(scores.get(i)); // Imprimir no ficheiro
            }
            pw.close();
        }catch(FileNotFoundException e){ //Excecao do ficheiro
            System.out.println("Ficheiro não encontrado");
        }
    }

    public String getTop10() {
        if (scores.isEmpty()) { // Verificacao
            return "Ainda não existem pontuações registadas.";
        }
        String text = ""; // Criacao de String para depois adicionar coisas
        int limit = Math.min(scores.size(), 10); // Verifica o minimo entre o tamanho do scores(ArrayList de Scores) e 10(Caso base)

        for (int i = 0; i < limit; i++) { // Ver ate ao limite
            Score s = scores.get(i); // Retirar o score
            text += (i + 1) + ". " + s.getName() + " — " + s.getMoves() + " movimentos | " + s.getTime() + "s\n"; // Acrescentar ao text para depois devolver tudo
        }

        return text;
    }
    
}
