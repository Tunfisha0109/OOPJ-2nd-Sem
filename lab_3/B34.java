// Write a program to convert temperature from Fahrenheit to Celsius. (Formula : c = f-32*5/9 )

import java.util.Scanner;
class B34{
    public static void main(String arg[]){
       
       Scanner sc= new Scanner(System.in);
       System.out.print("Enter the Fahrhenit:");
       float f= sc.nextFloat();

       float c=(f-32*5/9);
       System.out.print("C= "+c);

       sc.close();
    }
}