package singleton;

import java.util.Hashtable;

public class SingletonMain {

    public static void main(String[] args) {

        DatabaseConnection abcd = DatabaseConnection.getInstance("www.url.com", "abcd");
        abcd.connect();

        DatabaseConnection cred = DatabaseConnection.getInstance("www.google.com", "password");
        cred.connect();

        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1, "Gopal");
        hashtable.put(2, "Krishna");
        hashtable.put(3, "Gokhle");
        System.out.println(hashtable);

    }
}
