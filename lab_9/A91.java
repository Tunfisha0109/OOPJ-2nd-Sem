// Declare a class called Student having following data members:id_no, 
// no_of_subjects_registered, subject_code, subject_credits, grade_obtained and spi. 
// Define constructor and calculate_spi methods. Define main to instantiate an array for 
// objects of class student to process data of n students

import java.util.Scanner;
class Student{
    double id_no;
    int subject_registered;
    String[] subject_code;
    int[] subject_credits;
    String[] grade;
    float spi;

Student(double id_no,int sr){
    this.id_no = id_no;
    this.subject_registered=sr;
    this.subject_code=new String[sr];
    this.subject_credits=new int[sr];
    this.grade=new String[sr];
}
void getdata(){
    Scanner p=new Scanner(System.in);

        for (int i=0; i<subject_registered; i++) {
            System.out.print("Enter Subject Code:");
            subject_code[i] = p.next();

            System.out.print("Enter Subject Credits:");
            subject_credits[i] = p.nextInt();

            System.out.print("Enter Grade:");
            grade[i] = p.next();
        } 
        p.close();
}
void SPI(){
    float totalCredits = 0;
    float totalPoints = 0;    
    int gp = 0;

        for (int i = 0; i<subject_registered; i++) {
            if(grade[i].equals("A")) gp = 10;
            else if(grade[i].equals("B")) gp = 8;
            else if(grade[i].equals("C")) gp = 6;
            else if(grade[i].equals("D")) gp = 4;
            else if(grade[i].equals("E")) gp = 2;
            else if(grade[i].equals("F")) gp = 1;

            totalPoints += subject_credits[i] * gp;
            totalCredits += subject_credits[i];
        }

        spi = (totalPoints / totalCredits);
}
void display(){
    System.out.println("Student ID:"+id_no);
    System.out.println("SPI:"+spi); 
}
}
public class A91{
    public static void main(String args[]){
        Scanner p=new Scanner(System.in);

        System.out.print("Enter the number of student:");
        int n=p.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i<n; i++){
            System.out.print("Enter Student ID:");
            double id_no = p.nextDouble();

            System.out.print("Enter number of subjects registered:");
            int sr = p.nextInt();

            students[i] = new Student(id_no, sr);
            students[i].getdata();
            students[i].SPI();
            students[i].display();
        }        
      p.close();
    }
    
}