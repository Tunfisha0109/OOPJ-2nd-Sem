// Write a program to get 2 numbers from the user and print the sum of two numbers using command line and Scanner class.

import java.util.Scanner;
class A24{
    public static void main(String[] arg){
         int i = Integer.parseInt(arg[0]);
         int j = Integer.parseInt(arg[1]);

         System.out.println("Sum="+(i+j));

         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the number:");
         int m = sc.nextInt();

         System.out.println("Enter the number:");
         int n = sc.nextInt();

         System.out.println("Sum="+(m+n));
         sc.close();
    }
}