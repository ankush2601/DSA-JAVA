//LEETCODE 1423
//MAXIMUM POINTS WE CAN OPTAIN FROM THE CARD

package SlidingWindow;
import java.util.Scanner;

public class MaxCardPoints {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   //size of array
        int[] nums = new int[n];
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        int k = sc.nextInt();  //you can take this  size either from front or end
        int max = nums[0];

        int ans = maxSum(nums,k);  //calling the function
        System.out.println("Max Sum is: "+ ans);
    }
    public static int maxSum(int[] nums, int k){
        int lSum = 0 , rSum = 0;                     //lsum = left sum  and rsum = right sum
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < k; i++){
            lSum += nums[i];
        }
        max = lSum;
        int rInd = nums.length-1;
        for(int i = k-1; i >= 0; i--){
            lSum -= nums[i];       //remove one by one from starting
            rSum += nums[rInd];   // add one by one from last
            rInd--;
            max = Math.max(max,lSum + rSum);
        }
        return max;
    }
}
