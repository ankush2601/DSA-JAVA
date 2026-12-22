package BubbleSort_algo;

import java.util.Scanner;
//
//public class Basic_Sorting {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
//        int arr[]=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//
//        }for(int j=0;j<n-1;j++){
//        for(int i=0;i<n-1;i++ ){
//            if(arr[i]>arr[i+1]) {
//                int temp = arr[i];
//                arr[i] = arr[i + 1];
//                arr[i + 1] = temp;
//
//            }
//            }
//        }
//        for(int x:arr){
//            System.out.print(x+" ");
//        }
//    }
//
//}




//bubble sort optimized approach
//public class Basic_Sorting{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int arr[] = new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//
//        for(int i=0;i<n-1;i++){
//            boolean isSorted=true;
//            for(int j=0;j<n-1;j++){
//                if(arr[j]>arr[j+1]){
//                    isSorted=false ;
//                    break;
//                }
//            }
//            if(isSorted==true) break; //if already sorted then break the outer loop
//
//            for(int j=0;j<n-1;j++){
//                if(arr[j]>arr[j+1]){
//                    int temp=arr[j];
//                    arr[j]=arr[j+1];
//                    arr[j+1]=temp;
//                }
//            }
//        }
//        for(int x:arr){
//            System.out.print(x+" ");        }
//
//    }
//}






//method 3
public class Basic_Sorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            int swaps = 0;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j+1] = temp;
                    swaps++;
                }
            }
            if (swaps == 0) {
                break;
            }
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
}










