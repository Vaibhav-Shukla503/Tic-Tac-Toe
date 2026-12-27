package Tictactoe;

public class Board {
    private final int size;
    private final Symbols grid[][];
    public Board(int size){
        this.size=size;
        grid=new Symbols[size][size];
    }
    public int getSize(){
        return size;
    }

    public boolean isCellEmpty(int r,int c){
        if(grid[r][c]==null)
            return true;
        else
            return false;
    }
    public void placeMark(int r,int c,Symbols symbols){
        grid[r][c]=symbols;
    }
    public char getMark(int r,int c){
        if(grid[r][c]!=null)
        return grid[r][c].getMark();
        return 'F';
    }
    public void display(){
        for(int i=0;i<size;i++)
        {
            for(int j=0;j<size;j++){
                if(grid[i][j]!=null)
                System.out.print(grid[i][j].getMark()+" ");
                else
                    System.out.print("F");
            }
            System.out.println();
        }
        ;
    }
}
