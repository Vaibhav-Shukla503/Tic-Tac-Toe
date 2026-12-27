import Tictactoe.*;
import entities.FactoryProduct;
import entities.Product;
import entities.User;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        UserDatabase db1=UserDatabase.getInstance();
//        UserDatabase db2=UserDatabase.getInstance();
//        System.out.println(db1==db2);
//        /////
//        Product product= FactoryProduct.getObject("Clothings");
//        product.showInfo();
//        ///
//        User user=new User.Builder().setName("Vaibhav").setAge(18).build();
//        System.out.println(user.getName());
        Game game=new Game(new Board(3), rulesfactory.getObject("standard"));
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter players name");
        String p1=sc.nextLine();
        String p2=sc.nextLine();
        game.addPlayer(new Player(1,p1,new Symbols('X')));
        game.addPlayer(new Player(2,p2,new Symbols('O')));
        game.play();
        }
    }
