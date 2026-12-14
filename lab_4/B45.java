// Write a program to check whether a year is leap year or not.

import java.util.*;
public class B45{
    public static void main(String args[]){
           B45 obj=new B45();
           obj.leep();  
    }
    void leep(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the year:");
        int year=sc.nextInt();

        if((year%4==0 && year%100!=0) || year%400==0){
            System.out.print(+year);
            System.out.print(" is leep year");
        }
        else{
           System.out.print(+year);
           System.out.print(" is not leep year"); 
        }
        sc.close();
    }
}