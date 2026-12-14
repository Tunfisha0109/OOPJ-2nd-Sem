// Write a program to check that the given number is prime or not.

import java.util.*;
public class A44{
    public static void main(String args[]){
         A44 obj=new A44();
         obj.prime();
    }
    void prime(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int i,count=0;
        for(i=2; i<n; i++){
        if(n%i==0){
            count++;
        }
    }
    if(count==0){
        System.out.print(n+" is prime number");
    }
    else{
        System.out.print(n+" is not prime number");
    }

    sc.close();
}
}