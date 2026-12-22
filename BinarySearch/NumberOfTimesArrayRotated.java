package BinarySearch;

import java.util.Scanner;

public class NumberOfTimesArrayRotated {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int index=-1;
        int minEle=Integer.MAX_VALUE;
        int low=0,high=size-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[low]<=arr[mid]){
                index=low;
                minEle=Math.min(arr[low],minEle);
                low=mid+1;
            }
            else
                //if(arr[mid]<=arr[high])
            {
                index=mid;
                minEle=Math.min(arr[mid],minEle);
                high=mid-1;
            }
        }
        System.out.println("Given array is rotated "+index+" times.");
        System.out.println("Minimum element in the given array is: "+minEle);
    }
}
