package Array;

import java.util.*;
public class RotateArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size =sc.nextInt();
        int arr[] = new int[size];

        for(int i=0;i<size;i++){
            arr[i]= sc.nextInt();
        }
        int k=sc.nextInt();
        while (k!=0){
            int right = arr.length-1;
            int temp= arr[right];
            for(int j=1;j<size-1;j++){
                arr[j+1]=arr[j];
            }
            arr[0]=temp;
            k--;
        }
        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }
    }
}
