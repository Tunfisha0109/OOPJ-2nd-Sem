// Write an interactive program to print a diamond shape. For example, 
// if user enters the number 5, the shape will be as follows:
//  * * * * *
//  *       *
//  *       *
//  *       *
//  * * * * *

public class C56{
   public static void main(String args[]){
     for(int i=1; i<=5; i++){
        for(int j=1; j<=5; j++){
            if(j==1 || j==5 ||i==1 ||i==5){
                System.out.print("* ");
            }
            else{
                System.out.print("  ");
            }
        }
        System.out.println();
     }
   }
}