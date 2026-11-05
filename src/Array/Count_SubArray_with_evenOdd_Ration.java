package Array;

import java.util.Scanner;
//leetcode 4011 bruteForce
public class Count_SubArray_with_evenOdd_Ration {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  //size of the array
        int[] nums = new int[n];
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        int a = sc.nextInt();
        int b = sc.nextInt();

        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                boolean isValid = f(nums,i,j,a,b);
                if(isValid == true){
                    count++;
                   // break;
                }
            }
        }
        System.out.println("Total subarray are: "+ count);
    }
    public static boolean f(int[] nums, int start,int end,int a, int b){
        int x = 0, y = 0;
        for(int i = start; i <= end; i++){
            if(nums[i] % 2 == 0){
                x += 1;
            }
            else{
                y += 1;
            }
        }
        if(y > 0 ){
            return ((x / y) <= (a / b))? true:false;
        }
        return (Integer.MAX_VALUE <= (a / b))? true:false;
    }

}
