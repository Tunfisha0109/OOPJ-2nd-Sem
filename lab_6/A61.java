// Create class Student with attributes (name: String, roll_no:int, SPI:double, course: String).
//  Implement getter() and setter() method to assign data for 3 students and display it.

import java.util.*;
class Student{
    String name;
    int rollno;
    double SPI;
    String course;
    void getter(){
        System.out.println("Name:"+name);
        System.out.println("Roll no:"+rollno);
        System.out.println("SPI:"+SPI);
        System.out.println("Course:"+course);
    }
    void setter(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Student informatio:");
        name=sc.next();
        rollno=sc.nextInt();
        SPI=sc.nextDouble();
        course=sc.next();

        sc.close();
    }
}
public class A61{
    public static void main(String args[]){
       Student s1=new Student();
       Student s2=new Student();
       Student s3=new Student();

       s1.setter();
       s2.setter();
       s3.setter();

       s1.getter();
       s2.getter();
       s3.getter();
    }
}