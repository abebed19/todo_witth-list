
import java.util.HashMap;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author aaron
 */
public class Test {
    public static void main(String... args)
    {
        HashMap<String, Book> directory = new HashMap<>();
        
        Book headFirstJava = new Book("Head First Java:","........",2017);
        Book effectiveJava = new Book("Effective java Josh Bohl","one of the most widely used java book on junior level",2024);
        //Adding books to the catalog
        directory.put(headFirstJava.getName(), headFirstJava);
        directory.put(effectiveJava.getName(), effectiveJava);
        
        Book book1 = directory.get("JDBC");
        System.out.println(book1);
        System.out.println("---------------------------------------");
        
        book1 = directory.get("Head First Java:");
        System.out.println(book1);
        
        
      
        
        
        
        
    }
}
