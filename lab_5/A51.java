// Write a Java program to sum values of an array.

import java.util.*;
class A51{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int add[]=new int[n];
  
        for(int i=0; i<add.length; i++){
           System.out.print("Enter the "+i+" element:");
           add[i]=sc.nextInt();
        }
        A51 ad=new A51();
        ad.display(add);

        sc.close();
    }
    void display(int add[]){
        int sum=0;
        for(int i=0; i<add.length; i++){
            sum=sum+add[i];
        }
        System.out.print("Sum="+sum);
    }
}