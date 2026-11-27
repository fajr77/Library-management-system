/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;
import java.util.ArrayList;
/**
 *
 * @author fajer
 */
public class Library {
 private ArrayList<Book>books;

    public Library() {
    books = new ArrayList<>();
    }
    public void addBook(Book b){
    books.add(b);
    }
    public void showBooks(){
     for(Book b : books){
      b.printInfo();    
     }   
    }
    public Book findBookByTitle(String title){
     for(Book b : books){
     if(b.getTitle().equals(title)){
       return b;  
     }
     }   
     return null;
    }
}
