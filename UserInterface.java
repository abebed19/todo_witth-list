
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author aaron
 */
public class UserInterface {
    
    private TodoList todos;
    private Scanner input;
    public UserInterface(TodoList todoList, Scanner input){
        
        this.todos = todoList;
        this.input = input;
        
    }
    public void start(){
        
        while(true){
            System.out.print("Command: ");
            String command = input.nextLine();
            if(command.equals("stop")){
                break;
            }
            switch(command){
                case "add":
                    System.out.print("To add: ");
                    String taskTitle = input.nextLine();
                    todos.add(taskTitle);
                    break;
                case "list":
                    todos.print();
                    break;
                case "remove":
                    System.out.print("Which one is removed?");
                    int id  = Integer.valueOf(input.nextLine());
                    todos.remove(id);
                    break;
                default:
                    break;
                
                    
                 
                    
                    
            }
            
        }
        
    }
    
}
