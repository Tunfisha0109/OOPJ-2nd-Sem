// Write a Java program to copy all the elements of an array to another array and print 
// both the array elements.

import java.util.*;
public class B54{
    public static void main(String args[]){
         Scanner sc=new Scanner(System.in);

       System.out.print("Enter the number:");
       int n=sc.nextInt();

       int num[]=new int[n];

       for(int i=0; i<num.length; i++){
         System.out.print("Enter the "+i+" element:");
         num[i]=sc.nextInt();
       }
       for(int i=0; i<num.length; i++){
         System.out.println(num[i]);
       }
       B54 cp=new B54();
        cp.print(num);

        sc.close();
    }
    void print(int num[]){
        System.out.println();
        
        int copy[]=new int[num.length];
       for(int i=0; i<num.length; i++){
        copy[i]=num[i];
        System.out.println(copy[i]);
       } 
    }
}