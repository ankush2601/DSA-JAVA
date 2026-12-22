package BinarySearch;

import java.util.Scanner;
//time complexity:O(log(n))  n=size (constant time complexity)
public class Basics {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target: ");
        int target=sc.nextInt();
        System.out.print("Target is: "+binarySearch(arr,target));

    }
    public static int binarySearch(int arr[],int target){
        int n=arr.length;
        int low =0;
        int high =n-1;
        while(low<=high){
            int mid=(low+(high-low)/2);
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return -1;
    }
}
