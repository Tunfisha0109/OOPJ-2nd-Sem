// Write a Java program to create a class called Employee with methods called work() and 
// getSalary(). Create a subclass called HRManager that overrides the work() method and adds 
// a new method called addEmployee().

import java.util.*;
class Employee{
    String name;
    String work;
    float salary;

    Employee(String name, String work, float salary){
    this.name = name;
    this.work = work;  
    this.salary = salary; 
    }

   void Work(){
     System.out.println("Employee name:"+name);
     System.out.println("Employee Work:"+work);
    }

   void getSalary(){
     System.out.println("Employee name:"+name);
     System.out.println("Employee Salary:"+salary);
    }

}
class HRManager extends Employee{
    HRManager(String name, String work, float salary){
        super(name, work, salary);
    }
    void Work(){
     System.out.println("Employee name:"+name);
     System.out.println("Employee Work:"+work);
    }

    Employee addEmployee(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Employee Details:");
        System.out.print("Enter Name:");
        String name = sc.next();
        String work = sc.next();
        float salary = sc.nextFloat();
        sc.close();
        return new Employee(name, work, salary);
        
    }
}

 public class A92{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Employee Details:");
        String name = sc.next();
        String work = sc.next();
        float salary = sc.nextFloat();
        

        HRManager e1 = new HRManager(name,work,salary);
        e1.Work();
        Employee emp=e1.addEmployee();
        emp.Work();
        emp.getSalary();
        
        sc.close();
    }
}