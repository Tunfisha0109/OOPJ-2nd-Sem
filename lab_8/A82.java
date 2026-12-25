// WAP that counts the number of objects created using static.

class Count{
    static int count=0;

   Count(){
    count++;
   }
}
public class A82{
    public static void main(String args[]){
        
        System.out.print("Count="+Count.count);
    }
}