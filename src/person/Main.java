/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

/**
 *
 * @author fajer
 */
public class Main {
 public static void main(String[]args) {
  Book book1 = new Book(1002,"Emma","Jane Austen",false);
  book1.printInfo();
  Members m1 = new Members(1007,"Ahmed","00826") ;  
  m1.printInfo();
  book1.setIssued(true);  
  book1.printInfo();
  Library library1 = new Library();
  library1.addBook(book1);
  library1.showBooks();
  Book book2 = new Book(1003,"Frog and toad","Arnollad Lobel",false); 
  library1.addBook(book2); 
  Book result1 =library1.findBookByTitle("Emma");
  if(result1 != null){
      System.out.println("Book is found: ");
      result1.printInfo();
  }else{
      System.out.println("Book not found");
  }
  Book result2 =library1.findBookByTitle("harry potter");
  if(result2 != null){
      System.out.println("Book is found: " );
      result2.printInfo();
  }else{
      System.out.println("Book not found");
  }
  
 }  
}
