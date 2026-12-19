// Write an interactive program to print a string entered in a pyramid form. 
// For instance, the string "stream" has to be displayed as follows:
// s 
// st 
// str 
// stre 
// strea 
// stream

import java.util.*;
public class B55{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
        System.out.print("Enter the string name:");
        String a= sc.next();

        for(int i=0; i<a.length(); i++){
            for(int j=0; j<=i; j++){
                System.out.print(a.charAt(j));
            }
            System.out.println();
        }
        sc.close();
    }

}