/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author aaron
 */
public class Book {
    private String name;
    private String content;
    private int published;
    
    public Book(String name, String content, int published){
        this.name = name;
        this.content = content;
        this.published = published;
        
    }
    public String getName(){
        return name;
        
    }
    public String getContent(){
        return content;
    }
    public int getPublished(){
        return published;
    }
    
    public void setPublished(int published){
        this.published = published;
        
    }
    public void setContent(String content){
        this.content = content;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    @Override
    public String toString(){
        return "Name "+ this.name+"( "+this.published+" )\n" +
                
                "Content: "+this.content;
    }
    
}
