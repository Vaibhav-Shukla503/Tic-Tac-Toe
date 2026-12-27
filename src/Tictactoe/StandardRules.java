package Tictactoe;

public class StandardRules extends Rules{
    @Override

    public boolean isValidMove(Board board, int r, int c) {
        int n=board.getSize();
        if(r<0||c<0||r>=n||c>=n||!board.isCellEmpty(r,c))
        return false;
        else
            return true;

    }

    @Override
    public boolean checkWin(Board board, Symbols symbols) {
        int n=board.getSize();
        boolean win=true;
        for(int i=0;i<n;i++)
        {
            win=true;
            for(int j=0;j<n;j++)
            {
                if(board.getMark(i,j)== 'F'||board.getMark(i,j)!=symbols.getMark())
                {
                    win=false;
                    break;
                }
            }
            if(win)
                return true;
        }
        for(int i=0;i<n;i++)
        {
            win=true;
            for(int j=0;j<n;j++){
                if(board.getMark(j,i)=='F'||board.getMark(j,i)!=symbols.getMark())
                {
                    win=false;
                    break;
                }

            }
            if(win)
                return true;
        }
        win=true;
        for(int i=0;i<n;i++)
        {
            if(board.getMark(i,i)=='F'||board.getMark(i,i)!=symbols.getMark())
                win=false;

        }
        if(win)
            return true;
        win=true;
        for(int i=0;i<n;i++)
        {
            if(board.getMark(i,n-i-1)=='F'||board.getMark(i,n-i-1)!=symbols.getMark())
                win=false;

        }
        if(win)
            return true;
        return false;
    }

    @Override
    public boolean checkDraw(Board board) {
        int n=board.getSize();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(board.getMark(i,j)=='F')
                    return false;
            }
        }
        return true;
    }
}
