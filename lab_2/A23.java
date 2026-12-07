// Write a java program to take user input
// i. Through Command Line Argument.
// ii. Through Scanner class.

import java.util.Scanner;
class A23{
    public static void main(String[] arg){
         System.out.println("Value of a:"+arg[0]);
         System.out.println("Value of b:"+arg[1]);

         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the number:");
         int c = sc.nextInt();

         System.out.print("Enter the number:");
         int d = sc.nextInt();
     
        System.out.println("Value of c:"+c);
        System.out.println("Value of d:"+d);

        sc.close();
    }
}