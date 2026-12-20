// Implement an array with 5 elements in class A. Create four methods for array 
// operation(sortArray(), searchArray(), SumArray(), and avgArray()) and call all the four 
// methods using object.

import java.util.*;
public class B64{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int array[]=new int[n];

        for(int i=0; i<array.length; i++){
           System.out.print("Enter the "+i+" element:");
           array[i]=sc.nextInt();
        }
        B64 b=new B64();
        b.sortarray(array);
        b.searcharray(array);
        b.sumarray(array);
        b.avgarray(array);

        sc.close();
    }
  void sortarray(int array[]){
    int temp=0;
    for(int i=0; i<array.length-1; i++){
        for(int j=0; j<array.length-1; j++){
            if(array[j]>array[j+1]){
           temp=array[j];
           array[j]=array[j+1];
           array[j+1]=temp;
         }
        }
    }
    for(int i=0; i<array.length; i++){
        System.out.println(array[i]);
    }
  }
 void searcharray(int array[]){
     Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number to search an index:");
      int s= sc.nextInt();
      boolean found = false;
        for(int i=0; i<array.length; i++){
          if(array[i]==s){
             System.out.println("given element is present in array");
             found = true;  
               break;
             }
         }
          if (!found) {
        System.out.println("given element is not present in the array");
    }
    sc.close();
}
  void sumarray(int array[]){
    int sum=0;
    for(int i=0; i<array.length; i++){
      sum=sum+array[i];
    }
    System.out.println("Sum:"+sum);
  }
  void avgarray(int array[]){
     double avg=0;
     int sum=0;
     for(int i=0; i<array.length; i++){
      sum=sum+array[i];
      avg=sum/array.length;
    }
    System.out.println("Average:"+avg);
  }
}