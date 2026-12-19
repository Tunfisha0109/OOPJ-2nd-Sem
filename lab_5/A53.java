// Write a program to print given array in reverse order.

import java.util.*;
public class A53{
    public static void main(String args[]){
       Scanner sc=new Scanner(System.in);

       System.out.print("Enter the number:");
       int n=sc.nextInt();

       int rev[]=new int[n];

       for(int i=0; i<rev.length; i++){
        System.out.print("Enter the "+i+" element:");
        rev[i]=sc.nextInt();
       }
       A53 re=new A53();
       re.display(rev);
       re.revers(rev);

       sc.close();
    }
    void display(int rev[]){
        for(int i=rev.length-1; i>=0; i--){
          System.out.println(rev[i]);
        }
    }
    void revers(int rev[]){
        System.out.println();
        int temp;
        for(int i=0; i<rev.length/2; i++){
            temp=rev[i];
            rev[i]=rev[rev.length-i-1];
            rev[rev.length-i-1]=temp;
        }
        for(int i=0; i<rev.length; i++){
            System.out.println(rev[i]);
        }
    }  
}