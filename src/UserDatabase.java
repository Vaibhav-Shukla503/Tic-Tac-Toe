//1.singelton design pattern -> for crating sytem object used throughtout the appliaction
public class UserDatabase {
    private static  UserDatabase instance;
    private UserDatabase(){
        //private contrictor
    }
    public static UserDatabase getInstance() {
        if (instance == null)
            instance = new UserDatabase();

        return instance;
    }

}
