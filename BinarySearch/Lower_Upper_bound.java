package BinarySearch;

import java.util.Scanner;

public class Lower_Upper_bound {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target: ");
        int x=sc.nextInt();
        System.out.println("Lower Bound index is: "+lowerBound(arr,x));
        System.out.println("Upper Bound index is: "+upperBound(arr,x));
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
    public static int upperBound(int arr[],int x){
        int low=0;
        int high=arr.length-1;
        int ans1 = arr.length;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>x)
            {
                ans1=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans1;
    }

}
