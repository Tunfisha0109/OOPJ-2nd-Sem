// Write a program that reads a number in meters, converts it to feet, and displays the result.

import java.util.Scanner;
class B25{
    public static void main(String[] arg){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of Meter:");
        double m= sc.nextDouble();

        double f=(m*3.28);
        System.out.print("Feet= " +f);

        sc.close();
    }
}