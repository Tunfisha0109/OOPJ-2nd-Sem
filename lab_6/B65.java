// Write a Java program to create a class called Employee with a name, job title, 
// and salary attributes, and methods to calculate and update salary.

import java.util.*;
class Employee{
    String Name;
    String Job;
    double Salary;
    double totalsalary;
    double updatasalary;
    double updata;
 void setter(){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the information about empolyee:");
    Name=sc.next();
    Job=sc.next();
    Salary=sc.nextDouble();
    sc.close();
}
 void getter(){
    System.out.print("Empolyee Name:"+Name);
    System.out.print("Empolyee Job:"+Job);
    System.out.print("Empolyee Salary:"+Salary);
}
void calculate(){
     totalsalary=Salary*12;
}
void updata(){
     updata=Salary*(10/100);
     updatasalary=Salary+updata;
}void display(){
    System.out.print("Total salary:"+totalsalary);
    System.out.print("Upadata salary:"+updatasalary);
}
}
public class B65{
    public static void main(String args[]){
      Employee E1=new Employee();
      Employee E2=new Employee();

      E1.setter();
      E2.setter();

      E1.getter();
      E2.getter();

      E1.calculate();
      E2.calculate();

      E1.updata();
      E2.updata();
 
     E1.display();
     E2.display();     
}
}