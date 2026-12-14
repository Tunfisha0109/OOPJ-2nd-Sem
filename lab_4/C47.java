// Write a program in Java to print all 3-digit prime numbers.

import java.util.Scanner;
public class C47{
    public static void main(String args[]){
        C47 obj=new C47();
        obj.prime();
    }
    void prime(){
          Scanner sc=new Scanner(System.in);
          System.out.print("Enter the two number:");
          int n1=sc.nextInt();
          int n2=sc.nextInt();

        for(int i=n1; i<=n2; i++){
        int c=0;
        for(int j=2; j<i; j++){
           if(i%j==0){
            c++;
        }
        }
           if(c==0){
            System.out.println();
        }
       }
       sc.close();
     }
    }
