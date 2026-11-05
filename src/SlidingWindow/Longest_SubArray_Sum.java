package SlidingWindow;

import java.util.ArrayList;
import java.util.Scanner;

public class Longest_SubArray_Sum {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);

       int n = sc.nextInt();  //size
       int nums[] = new int[n];
       for(int i = 0; i < n; i++){
           nums[i] = sc.nextInt();
       }

       int c = 0;
       for(int i = 0; i < n; i++){
           for(int j = i; j < n; j++){
               for(int k = i; k <= j; k++){
                   System.out.print(nums[k]+" ");
                   if(k==j){
                       c++;
                   }
               }
               System.out.println();
           }
       }
   System.out.println("Total Subarray are: "+c);
   }
}
