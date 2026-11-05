package BinarySearch;

import java.util.Scanner;

public class SearchIn_Sorted_RotatedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("What is teh size of the array:");

        int size = sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Target element is: ");
        int target=sc.nextInt();

        System.out.println(searchInSortedRotatedArray(arr,target));
    }
    public static int searchInSortedRotatedArray(int arr[],int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid =low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            //left sorted part

            if(arr[low]<=arr[mid] ){
                if(arr[low] <= target && arr[mid]>=target){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }

            //right part sorted part

            else{
                if(arr[mid]<=target && target<=arr[high]){
                    low=mid+1;
                }
                else{
                    high=mid+1;
                }
            }

        }
        return -1;
    }
}
