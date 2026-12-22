package SlidingWindow;

import java.util.Scanner;

public class Max_SubArray_Sum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();           //size of array
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();           //size of the subArray

        int sum = 0;
        for(int i = 0; i < k; i++){    //store sum of the first k elements
            sum += arr[i];
        }

        int l = 0,r = k-1;
        int max = Integer.MIN_VALUE;
        while(r < n-1){
            sum -= arr[l];
            l++;
            r++;
            sum += arr[r];
            max = Math.max(max,sum);
        }
        System.out.println("Max Subarray sum is: "+max);
    }
}
