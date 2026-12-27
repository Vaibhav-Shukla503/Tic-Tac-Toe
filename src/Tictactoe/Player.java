package Tictactoe;

public class Player {
    private final int id;
    private final  String name;
    private final Symbols symbols;
    private  int score;

    public Player(int id,String name,Symbols symbols){
        this.id=id;
        this.name=name;
        this.symbols=symbols;
        this.score=0;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Symbols getSymbols(){
        return symbols;
    }

    public void increasescore(){
        score++;
    }
    public int getScore(){
        return score;
    }

}
