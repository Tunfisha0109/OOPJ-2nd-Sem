// Write a program that prompts the user to enter a letter and check whether a letter is a vowel or a constant.

import java.util.Scanner;
class C26{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the letter:");
        char v = sc.next().charAt(0);

        if(v=='a' || v=='e' || v=='i' || v=='o' || v=='u' || v=='A' ||v=='E' || v=='I' || v=='O' || v=='U'){
            System.out.print("This letter is Vowel");
        }
        else{
            System.out.print("This letter is constant");
        }

        sc.close();
    }
}