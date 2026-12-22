// Create a class which ask the user to enter a sentence, and it should display count of each 
// vowel type in the sentence. The program should continue till user enters a word “quit”. 
// Display the total count of each vowel for all sentences.

import java.util.*;
class Example{
    String w;

void display(){
    Scanner sc=new Scanner(System.in); 
    while(true){
        System.out.print("Enter the sentence:");
        w=sc.nextLine();
        if(w.equals("quit")){
            break;
        }
        else{
            int c1=0,c2=0,c3=0,c4=0,c5=0;
            for(int i=0; i<w.length(); i++){
                char c=w.charAt(i);
                if(c=='a'){
                    c1++;
                }
                if(c=='e'){
                    c2++;
                }
                if(c=='i'){
                    c3++;
                }
                if(c=='o'){
                    c4++;
                }
                if(c=='u'){
                    c5++;
                }
            }
            System.out.println("A="+c1);
            System.out.println("E="+c2);
            System.out.println("I="+c3);
            System.out.println(c4);
            System.out.println(c5);
        }
    }

    sc.close();
}
}
public class B73{
   public static void main(String args[]){

      Example e=new Example();
      e.display();
   }
}