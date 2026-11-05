package BinarySearch;

import java.util.Arrays;
import java.util.Scanner;

public class FirstAndLastIndex {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        int arr[]=new int[n];   //all elements must be in the sorted form due to binary search
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element which to be found: ");
        int x=sc.nextInt();

        //call pairPrint to print the first and the last index of the array

        System.out.println("Lower and Upper bound index is "+ (pairPrint(arr, x, n)));



    }
    public static int[] pairPrint(int arr[],int x,int n){
        int a[]={-1,-1};
        int lb=lowerBound(arr,x);

        if(lb==n || arr[lb]!=x ){
            return a;
        }
        a[0]=lb;
        a[1]=upperBound(arr,x)-1;
        return a;


    }
    public static int lowerBound(int arr[],int x){
        int low=0;
        int high=arr.length-1;
        int ans =arr.length;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>=x){
                ans=mid;
                high=mid-1;

            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public static int upperBound(int arr[],int x) {
        int low = 0;
        int high = arr.length - 1;
        int ans1 = arr.length;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] > x) {
                ans1 = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans1;
    }
}
