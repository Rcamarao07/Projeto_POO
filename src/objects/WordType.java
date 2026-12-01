package objects;


public enum WordType {

    IS("word-is",WordProperty.VERB),
    MOVE("word-move",WordProperty.PROPERTY),
    STOP("word-stop",WordProperty.PROPERTY),
    WIN("word-win",WordProperty.PROPERTY),
    BOX("word-box",WordProperty.SUBJECT);


    private final String word; // Nome da WORD
    private final WordProperty property; // Propriedade da WORD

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
    
    
}
