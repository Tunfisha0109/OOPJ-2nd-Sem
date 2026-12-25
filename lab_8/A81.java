// Write a program to add two different Time class’s objects. Time class contains 3
// fields hours, Minute and Seconds. (Take input from user and assume user will
// always enter a valid data, e.g. if Time1 is 02:55:55 and Time2 is 03:07:10 then
// result is 06:03:05)

import java.util.*;
class Time{
    int m,h,s;

void setter(){
   Scanner sc= new Scanner(System.in);
   System.out.print("Enter the hour min second:");
   h=sc.nextInt();
   m=sc.nextInt();
   s=sc.nextInt();

   sc.close();
}
void getter(){
    System.out.println(h+":"+m+":"+s);
}
void add(Time a ,Time b ,Time c){
    h=a.h+b.h+c.h;
    m=a.m+b.m+c.m;
    s=a.s+b.s+c.s;
    while(s>=60){
        m++;
        s-=60;
    }
    while(m>=60){
      h++;
      m-=60;
    }
    System.out.print(h+":"+m+":"+s);
}
}
public class A81{
    public static void main(String args[]){
        Time t1=new Time();
        Time t2=new Time();
        Time t4=new Time();
        Time t3=new Time();

        t1.setter();
        t2.setter();
        t4.setter();

        t1.getter();
        t2.getter();
        t4.getter();

        t3.add(t1,t2,t4);

    }
}