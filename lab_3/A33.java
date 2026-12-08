// Write a program to calculate the area of Rectangle.

import java.util.Scanner;
class A33{
    public static void main(String arg[]){

        Scanner sc= new Scanner (System.in);
        System.out.print("Enter the b:");
        float b= sc.nextFloat();

        System.out.print("Enter the h:");
        float h= sc.nextFloat();

        System.out.println("Ans= "+(b*h));
        sc.close();
    }
}