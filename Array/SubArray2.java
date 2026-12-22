package Array;

import java.util.*;
public class SubArray2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n= sc.nextInt();  //
        int arr[]=new int[n];
        int sum=0;
        int maxSum=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                sum=0;
                for(int k=i;k<=j;k++){

                    System.out.print(arr[k]);
                    sum+=arr[k];

                    if (sum>=maxSum){
                        maxSum=sum;
                    }

                }
                System.out.print(" Sum is"+sum);


                System.out.println();

            }
        }
        System.out.println("Max Array Sum is:"+maxSum);


    }

}
