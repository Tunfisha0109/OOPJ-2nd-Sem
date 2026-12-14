// Write a program to check whether a number is even or odd.

import java.util.Scanner;
public class A42{
   public static void main(String args[]){
     A42 obj=new A42();
     obj.even();
   } 
   void even(){
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter the number:");
      int a=sc.nextInt();

      if(a%2==0){
        System.out.print("Number is even");
      }
      else{
        System.out.print("Number is odd");
      }
      sc.close();
   }
}