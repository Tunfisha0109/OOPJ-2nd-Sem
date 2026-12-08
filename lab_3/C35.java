// Write a program that prompts the user to enter three numbers. Find the largest number.

import java.util.Scanner;
class C35{
    public static void main(String arg[]){
      
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number:");
      int a=sc.nextInt();

       System.out.print("Enter the number:");
       int b=sc.nextInt();

       System.out.print("Enter the number:");
       int c=sc.nextInt();

       if(a>b && a>c){
        System.out.println(+a);
       }
       else if(b>a && b>c){
        System.out.println(+b);
       }
       else{
        System.out.println(+c);
       }

       sc.close();
    }
}