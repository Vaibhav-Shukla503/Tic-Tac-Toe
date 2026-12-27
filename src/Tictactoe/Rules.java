package Tictactoe;

public abstract class Rules {
    public abstract boolean isValidMove(Board board,int r,int c);
    public abstract boolean checkWin(Board board,Symbols symbols);
    public abstract boolean checkDraw(Board board);
}
