// Write a program that creates and initializes a four integer element array. Calculate 
// and display the average of its values.

import java.util.*;
public class A52{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

         System.out.print("Enter the number:");
         int n=sc.nextInt();

        int sar[]=new int[n];

        for(int i=0; i<sar.length; i++){
            System.out.print("Enter the "+i+" element:");
            sar[i]=sc.nextInt();
        }
        A52 av=new A52();
        av.display(sar);

        sc.close();
    }
    void display(int sar[]){
        float sum=0,avr=0;
        for(int i=0; i<sar.length; i++){
           sum=sum+sar[i];
           avr=sum/4;
        }
        System.out.print("Average="+avr);
    }
}