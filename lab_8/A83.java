// Write a Java program to create a class called BankAccount with instance variables 
// 'accountNo' and balance, and static variables bankName and interestRate. Implement 
// static methods to get and set the static variables. Create three BankAccount objects 
// and print their details along with the static variables.

import java.util.*;
class Bank{
    double accno;
    float balance;
    static String name;
    static float ir;

static void setter(){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter bankname and iterestrate:");
    name=sc.next();
    ir=sc.nextFloat();
    sc.close();
}
void set(){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the accno and balance:");
    accno=sc.nextDouble();
    balance=sc.nextFloat();
    sc.close();
}
void getter(){
    System.out.println();
    System.out.println("Bank Name:"+name);
    System.out.println("Acount Number:"+accno);
    System.out.println("Balance:"+balance);
    System.out.print("Interestrate:"+ir);
    System.out.println();
}
}
public class A83{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
    //    Bank b1=new Bank(); 
    //    Bank b2=new Bank();
    //    Bank b3=new Bank(); 


    //    b1.set();
    //    b2.set();
    //    b3.set();

    //    b1.getter(); 
    //    b2.getter();
    //    b3.getter();  

        Bank.setter(); 
       int size;
       System.out.print("Enter the size of array:");
       size=sc.nextInt();

       Bank arr[]=new Bank[size];

       for(int i=0; i<arr.length; i++){
             arr[i]=new Bank();
             arr[i].set();
             arr[i].getter();
       }

       sc.close();
    }
}