// Write a program to create circle class with area function to find area of circle.

import java.util.*;
class Circle{
    double r;

void setter(){
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter the r:");
   r=sc.nextDouble();

   sc.close();
}
void getter(){
    double area=(3.14*r*r);
    System.out.print("Area of circle:"+area);
}
}
public class A71{
     public static void main(String args[]){
     Circle c=new Circle();

     c.setter();
     c.getter();
    }
}