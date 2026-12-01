package objects;


public enum WordType {

    IS("word-is",WordProperty.VERB),
    MOVE("word-move",WordProperty.PROPERTY),
    STOP("word-stop",WordProperty.PROPERTY),
    WIN("word-win",WordProperty.PROPERTY),
    PLAY("word-play",WordProperty.PROPERTY),   // usada no menu: tocar no objeto comeca o jogo
    RULES("word-rules",WordProperty.PROPERTY), // usada no menu: tocar no objeto mostra as regras
    BOX("word-box",WordProperty.SUBJECT),
    ROCK("word-rock",WordProperty.SUBJECT);


    private final String word; // nome da WORD
    private final WordProperty property; // propriedade da WORD

    private WordType(String word,WordProperty property){
        this.word=word;
        this.property=property;
    }

    public String getWord(){
        return this.word;
    }

    public WordProperty getProperty(){
        return this.property;
    }

    public String getFileName(){
        return "word" + name().charAt(0) + name().substring(1).toLowerCase();  // nome usado nos ficheiros dos niveis (BOX -> "wordBox")
    }

    public static WordType fromFileName(String fileName){  // devolve o WordType correspondente ao nome do ficheiro, ou null se nao existir
        for(WordType w : values()){
            if(w.getFileName().equals(fileName)){
                return w;
            }
        }
        return null;
    }
    
    
}
