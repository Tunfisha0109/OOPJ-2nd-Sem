// There is an integer array nums sorted in ascending order (with distinct values). 
// Prior to being passed to your function, nums is possibly rotated at an unknown pivot 
// index k (1 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], 
// ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]] (0-indexed). For example, 
// [0,1,2,4,5,6,7] might be rotated at pivot index 3 and become [4,5,6,7,0,1,2]. 
// Given the array nums after the possible rotation and an integer target, return the 
// index of target if it is in nums, or -1 if it is not in nums.[C] Example 1: Input: 
// nums = [4,5,6,7,0,1,2], target = 0 Output: 4 Example 2: Input: nums = [4,5,6,7,0,1,2], 
// target = 3 Output: -1

import java.util.*;
public class C57{
    public static void main(String[] arg){

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();

        int arr[]=new int[n];

         for(int i=0;i<arr.length;i++){
            System.out.print("Enter the "+i+" element:");
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        C57 cp=new C57();
        cp.function(arr);

        sc.close();
    }
    void function(int arr[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the pivot number:");
        int p = sc.nextInt();

        int temp=0;
        for(int j=0; j<p; j++){
            for(int i=0;i<arr.length-1;i++){
            temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");

        }
        System.out.print("\nEnter target:");
        int tar=sc.nextInt();
        boolean b=false;
        for(int i=0; i<arr.length; i++){
            if(tar==arr[i]){
                System.out.print(i);
                b=true;
            }
        }
        if(b==false){
            System.out.print("-1");
        }

        sc.close();
    }
}
