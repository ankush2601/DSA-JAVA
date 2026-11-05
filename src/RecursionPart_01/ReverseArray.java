package RecursionPart_01;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int arr[] = {1,2,3,4,5};
        System.out.println("Before"+ Arrays.toString(arr));
        int n=arr.length;
        reverse(arr,0,arr.length-1);
        for(int x:arr){
            System.out.print(x+" ");
        }
        System.out.println("After"+ Arrays.toString(arr));
    }
    public static void reverse(int arr[],int start,int end){
        //base case

        if(start>=end){
            return ;
        }
        swap(arr,start,end);//swap the elements
        reverse(arr,start+1,end-1);
    }
    //fuction to swap the array
    public static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

    }
}
