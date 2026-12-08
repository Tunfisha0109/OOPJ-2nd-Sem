// Write a program to create basic calculator by getting 2 numbers and an 
// operation(+,-,/,*,%) from the user and apply the operation given in a 
// string on the given numbers.

import java.util.Scanner;
class A32{
    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int a = sc.nextInt();

        System.out.print("Enter the secound number:");
        int b=sc.nextInt();

        System.out.print("Enter the opreter:");
        char c= sc.next().charAt(0);

        switch(c){
           case'+':
               System.out.print("ans= " +(a+b));
            break;
            case'-':
              System.out.print("ans= " +(a-b));
            break;  
            case'*':
              System.out.print("ans= " +(a*b));
            break;
            case'/':
              System.out.print("ans= " +(a/b));
            break;  
            case'%':
              System.out.print("ans= " +(a%b));
            break;  
            default:
              System.out.print("Invalide operator");
        }
        sc.close();
    }
}