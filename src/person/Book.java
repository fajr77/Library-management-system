/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

/**
 *
 * @author fajer
 */
public class Book {
   private int bookId;
   private String title;
   private String author;
   private boolean isIssued;

    public Book(int bookId, String title, String author, boolean isIssued) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = isIssued;
    }
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIsIssued() {
        return isIssued;
    }

    public void setIsIssued(boolean isIssued) {
        this.isIssued = isIssued;
    }
    public void printInfo(){
    System.out.println("ID: " + bookId);
    System.out.println("Title : " + title);
    System.out.println("Author: " + author);
    System.out.println("Issued: " + isIssued);
    }
   
}
