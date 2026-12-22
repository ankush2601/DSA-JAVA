package Sorting_algorithm;

import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int first=arr[0];
        for(int i=0;i<size-2;i++){
             arr[i]=arr[i+1];

        }
        arr[size-1]=first;
        for(int i=0;i<size;i++){
            arr[i]=arr[i+1];

        }
    }

}
