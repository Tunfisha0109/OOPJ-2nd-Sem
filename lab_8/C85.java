// Write a Java program to create a class called House with private instance variables address,
//  numberOfRooms, and area. Provide public getter and setter methods to access and modify 
// these variables. Add a method called calculatePrice() that returns the price of the house 
// based on its area and a price per square meter.

import java.util.*;
class House{
    String addres;
    int houseno;
    float area,TotalPrice;
    float price = 1000;

void setter(){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the addres houseno ans area:");
    addres=sc.next();
    houseno=sc.nextInt();
    area=sc.nextFloat();
    sc.close();
}

float calculate(){
    TotalPrice = area * price;
    return TotalPrice;
}

}
public class C85{
    public static void main(String args[]){
       House h1=new House();
       h1.setter();
       h1.calculate();
       System.out.println("Total Price: "+h1.TotalPrice);
    }
}