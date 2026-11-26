/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package person;

/**
 *
 * @author fajer
 */
public class Person {

   private int id;
   private String name;
   private String phone;
   
   public Person(int id, String name, String phone){
    this.id=id;
    this.name=name;
    this.phone=phone;
   }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
    public void printInfo(){
     System.out.println("ID: " + id);
     System.out.println("Name: " + name);
     System.out.println("Phone: " + phone);
    }
    
}
