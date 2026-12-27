package entities;

public class FactoryProduct {

   public static  Product getObject(String product){
        if(product.equals("Clothings"))
            return new Clothings();
        else if(product.equals("Electronics"))
            return new Electronics();
        else
            return null;
    }
}
