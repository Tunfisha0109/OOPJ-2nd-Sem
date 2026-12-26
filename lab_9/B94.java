// Declare a class called book having author_name as private data member. Extend book class 
// to have two sub classes called book_publication & paper_publication. Each of these classes
// have private member called title. Write a complete program to show usage of dynamic method 
// dispatch (dynamic polymorphism) to display book or paper publications of given author.

import java.util.Scanner;
class Book{
  private String author_name;

    Book(String author_name){
    this.author_name=author_name;
  }
  void display(){
    System.out.println("Author name :"+author_name);
  }
}

class Book_publication extends Book{
   private String book_title;
   Book_publication(String author,String title){
    super(author);
    this.book_title=title;
   }    
   void display(){
       super.display();
       System.out.println("Book Title :"+book_title);
   }
}

class parper_publication extends Book{
   private String book_title;
   parper_publication(String author,String title){
    super(author);
    this.book_title=title;
} 
 void display(){
       super.display();
       System.out.println("Book Title :"+book_title);
   }
}

public class B94{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the author name, book title:");
        String author_name=sc.next();
        String book_title=sc.next();

        Book b=null;
        System.out.print("Entre the choice:");
        int choice=sc.nextInt();

        switch (choice) {
            case 1:
                b=new Book_publication(author_name, book_title);
                break;
        
            default:
                b=new parper_publication(author_name, book_title);
                break;
        }
        b.display();

        sc.close();
    }
}
