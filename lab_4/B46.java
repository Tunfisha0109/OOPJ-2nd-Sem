// Write a program to find that given Number is palindrome or not.

import java.util.*;
public class B46{
    public static void main(String args[]){
          B46 obj=new B46();
           obj.palindrome(); 
    }
    void palindrome(){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();

        int original=num;
        int reverse=0;

        while(num!=0){
           int digit = num % 10;
            reverse=(reverse*10)+digit;
            num = num / 10;
        }
        if(reverse==original){
            System.out.print(original+" is palindrome number");
        }
        else{
            System.out.print(original+" is not palindrome number");
        }
        sc.close();
    }
}