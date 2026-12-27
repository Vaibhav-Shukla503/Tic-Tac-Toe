package Tictactoe;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Game {

    private final Board board;
    private final Deque<Player> players;
    private final Rules rules;

    public Game(Board board,Rules rule){
        this.board=board;
        this.rules=rule;
        this.players=new ArrayDeque<>();
    }
    public void addPlayer(Player player){
        players.addLast(player);
    }
    Scanner sc=new Scanner(System.in);
    public void play(){
        while(true){
            board.display();

            Player playing=players.peek();
            System.out.println(playing.getName()+" "+playing.getSymbols().getMark());

            System.out.println("Enter ur r,c");
            int r=sc.nextInt();
            int c=sc.nextInt();
            if(rules.isValidMove(board,r,c)){
                board.placeMark(r,c,playing.getSymbols());

            }
            else
            {
                System.out.println("Wrong move try again!");
                continue;
            }
            boolean win=rules.checkWin(board,playing.getSymbols());
            System.out.println("win="+win);
            if(rules.checkWin(board,playing.getSymbols())){
                playing.increasescore();
                System.out.println("player "+playing.getName()+"is the winner with symbol "+playing.getSymbols().getMark()+" with score "+playing.getScore());

                break;
            }
            if(rules.checkDraw(board))
            {
                System.out.println("It is a draw");
                break;
            }
            players.addLast(players.removeFirst());
        }
    }



}
