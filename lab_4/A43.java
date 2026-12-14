// Write a program to find maximum no from given 3 no.(without if-else).

import java.util.Scanner;
public class A43{
    public static void main(String args[]){
       A43 obj=new A43();
       obj.max();
    }
    void max(){
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the three number:");
       int a=sc.nextInt();
       int b=sc.nextInt();
       int c=sc.nextInt();

       int ans=((a>b) && (a>c))?(a):((b>a && b>c)?(b):(c));
       System.out.print("The maximum number is "+ans);

       sc.close();
    }
}