// Write a Java program to find the angle between the hour and minute hands.

import java.util.*;
class angle{
    double min;
    double hour;
void setter(){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter the hour and minute:");
    hour=sc.nextDouble();
    min=sc.nextDouble();

    sc.close();
} 
void getter(){
    double angle1=min*6;
    double angle2=(hour*30)+(min*0.5);
    double finalangle=Math.abs(angle2-angle1);

    System.out.print("Finalangle:"+finalangle);
}   
}
public class A72{
    public static void main(String args[]){
      angle a=new angle();

      a.setter();
      a.getter();
    }
}