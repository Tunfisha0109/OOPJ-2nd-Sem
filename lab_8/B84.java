// Write a Java program to create a class called Area with a static final variable PI=3.14159. 
// Implement a method to calculate the area of a circle given its radius.

import java.util.*;
class Cricle{
    double r;
    static double pie=3.14;
void setter(){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter the cricle radiuse:");
    r=sc.nextDouble();
    sc.close();
}
void getter(){
    double area=(r*r*pie);
    System.out.println("Area of cricle:"+area);
}
}
public class B84{
    public static void main(String args[]){
        Cricle c1=new Cricle();
        Cricle c2=new Cricle();

        c1.setter();
        c2.setter();

        c1.getter();
        c2.getter();

    }
}