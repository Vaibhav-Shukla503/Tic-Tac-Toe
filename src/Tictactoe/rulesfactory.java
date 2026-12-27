package Tictactoe;

public class rulesfactory {

   private Rules rules;

     public static Rules getObject(String type){
          if(type.equals("standard"))
              return new StandardRules();
          else
              return null;
      }


}
