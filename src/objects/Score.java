package objects;

public class Score {
    private final int time;
    private final int moves;
    private final String name;

    public Score(String score){ // construir um SCORE a partir de uma String
        String[] scoreParts = score.split(";"); 
        this.moves= Integer.parseInt(scoreParts [1]);
        this.time = Integer.parseInt(scoreParts[2]);
        this.name = scoreParts[0];
    }

    public int getTime(){
        return this.time;
    }

    public int getMoves(){
        return this.moves;
    }

    public String getName(){
        return this.name;
    }

    @Override 
    public String toString(){
        return name+";"+moves+";"+time;
    }
}
