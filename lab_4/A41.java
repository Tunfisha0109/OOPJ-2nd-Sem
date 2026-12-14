// The marks obtained by a student in 5 different subjects are input through the keyboard. 
// The student gets a division as per the following rules: 
// I. Percentage above or equals to 60-first division 
// II. Percentage between 50 to 59-second division 
// III. Percentage between 40 and 49-Third division 
// IV. Percentage less than 40-fail Write a program to calculate the division obtained by 
// the student.

import java.util.Scanner;
public class A41{
    public static void main(String args[]){
       A41 obj=new A41();
        obj.result();
    }
    void result(){
      Scanner sc=new Scanner(System.in);  

     System.out.print("Enter the five subject marks:");
     float a=sc.nextFloat();
     float b=sc.nextFloat();
     float c=sc.nextFloat();
     float d=sc.nextFloat();
     float e=sc.nextFloat();
      float percentage=(a+b+c+d+e)/5;

      if(percentage>=60){
        System.out.print("First divison");
      }
      else if(percentage>=50 && percentage<=59){
        System.out.print("Second division");
      }
      else if(percentage>=40 && percentage<=49){
        System.out.print("Thired division");
      }
      else if(percentage<40){
        System.out.print("Fail");
      }
      sc.close();
    }
}