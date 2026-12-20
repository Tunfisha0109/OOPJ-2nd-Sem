// Create class BankDemo and Account(accNum:int, accType:String, balance: double). 
// Implement getter() and setter() method to assign and display data for 3 students.

import java.util.*;
class Bank{
    int number;
    String type;
    double balance;
void setter(){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the bank information:");
    number=sc.nextInt();
    type=sc.next();
    balance=sc.nextDouble();

    sc.close();
}
void getter(){
    System.out.println("Account Name:"+number);
    System.out.println("Account Type:"+type);
    System.out.println("Account Balance:"+balance);
}
}
public class A63{
    public static void main(String args[]){
     Bank b1=new Bank();
     Bank b2=new Bank();
     Bank b3=new Bank();

     b1.setter();
     b2.setter();
     b3.setter();

     b1.getter();
     b2.getter();
     b3.getter();
    }
}