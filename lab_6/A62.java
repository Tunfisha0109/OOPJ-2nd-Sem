// Create class Cube with attributes (height, width and depth with double datatype). 
// Implement getter() and setter() method to assign data for 2 cubes. Create method volume() 
// to calculate volume for 2 cubes.

import java.util.*;
class Cube{
    double height;
    double width;
    double depth;

    void setter(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the informatio:");
        height=sc.nextDouble();
        width=sc.nextDouble();
        depth=sc.nextDouble();

        sc.close();
    }
    void getter(){
        System.out.println("Height:"+height);
        System.out.println("Width:"+width);
        System.out.println("Depth:"+depth);
    }
    void volume(){
        double A=height*width*depth;
        System.out.println("volume:"+A);
    }
}
public class A62{
    public static void main(String args[]){
       Cube c1=new Cube();
       Cube c2=new Cube();
       
       c1.setter();
       c2.setter();

       c1.getter();
       c2.getter();

       c1.volume();
       c2.volume();
    }
}