package BinarySearch;

import java.util.Scanner;

public class SingleElement_InSortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int arr[]=new int[size];

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }                                                       //Brute Force Approach
        for(int i=0;i<size;i++ ){
            if(i==0){
                if(arr[i]!=arr[i+1]){            //for the first element
                    System.out.println("Unique element is "+arr[i]+" and index is "+i);
                    break;
                }
                else if(i==size-1){               //for last element
                    if(arr[i]!=arr[i-1]){
                        System.out.println("Unique element is "+arr[i]+" and index is "+i);
                        break;
                    }
                }
                else{
                    if(arr[i]!=arr[i-1] && arr[i]!=arr[i+1] ){
                        System.out.println("Unique element is "+arr[i]+" and index is "+i);
                        break;
                    }
                }
            }
        }
    }
}
