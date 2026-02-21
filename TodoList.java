
import java.util.ArrayList;
import java.util.List;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author aaron
 */
public class TodoList {
    
    private List<String> tasks = new ArrayList<>();
                             
    public TodoList(){
        
    }
    public void add(String task){
        tasks.add(task);
        
    }
    public void print(){
        
        for(int i = 0;i< tasks.size();i++){
           System.out.println((i+1)+ ": "+ tasks.get(i));
        }
        
    }
    public void remove(int number)
    {
        int index = number -1;
        tasks.remove(index);
        
    } 
    public static void main(String... args){
        
       
        TodoList list = new TodoList();
        list.add("read the course material");
        list.add("watch the latest fool us");
        list.add("take it easy");
        list.print();
        list.remove(2);
        list.print();
        list.add("buy rasins");
        list.print();
        list.remove(1);
        list.remove(1);
        list.print();
            
    }
    
}
