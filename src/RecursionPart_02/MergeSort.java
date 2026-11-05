//package RecursionPart_02;
//
//import java.util.Scanner;
//
//public class MergeSort {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//
//    }
//    public void mergeSort(int arr,int low,int high){
//        int mid=(low+high)/2;
//        //base case
//        if(low>=mid){
//            return;
//        }
//        mergeSort(arr,low,mid);
//        mergeSort(arr,mid+1,high);
//        merge(arr,low,mid,high);
//    }
//    public void merge(int arr[],int low,int mid,int high){
//        int temp[]=new int[arr.length];
//        //low->mid
//        //mid+1->high
//        int left=low;
//        int right=mid+1;
//        while(left<=mid&&right<=high){
//            if(temp[left]<=temp[mid]){
//                temp[left]=
//            }
//        }
//    }
//
//}
