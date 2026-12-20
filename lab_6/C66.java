// Write a program to find length of string and print second half of the string.

import java.util.*;
public class C66{ 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string:");
        String str = sc.next();

        int length = str.length();
        System.out.println("Length of the string:"+length);

        int mid = length / 2;
        String secondHalf = str.substring(mid);
        System.out.println("Second half of the string:"+secondHalf);

        sc.close();
    }
}
