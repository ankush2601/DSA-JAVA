//package RecursionPart_02;
//
//import java.util.Scanner;
//
//public class QuickSort {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
//        int arr[]=new int[n];
//
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        int low=0;
//        int high=n-1;
//        System.out.println("quickSort:"+quickSort(arr,low,high));
//
//    }
//    public  int[] quickSort(int arr[],int low,int high){
//        qs(arr,0,arr.length-1);
//        return arr;
//    }
//    public int partion(int arr[],int low,int high){
//        int pivot=arr[low];
//        int i=low;
//        int j=high;
//        while(i<j){
//            while(arr[i]<=arr[pivot] && i<=j){
//                i++;
//            }
//            while(arr[j]>arr[pivot]&& j>=low+1){
//                j--;
//            }
//            if(i<j){      //swap
//                int temp=arr[i];
//                arr[i]=arr[j];
//                arr[j]=temp;
//            }
//        }
//        //swap partion index with pivot;
//        int temp1=arr[low];
//        arr[low]=arr[j];
//        arr[j]=temp1;
//
//        return j;
//    }
//    public void  qs(int arr[],int low,int high){
//        if(low<high){
//            int partionInd=partion( arr, low, high);
//            qs(arr,low,partionInd-1);
//            qs(arr,partionInd+1,high);
//        }
//    }
//}
