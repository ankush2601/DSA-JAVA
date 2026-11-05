package HashMap;

//Given an integer array nums and an integer k, return true if there are two distinct indices i and j in the array such that:
//
//        nums[i] == nums[j]
//        and abs(i - j) <= k

//Input: nums = [1,2,3,1], k = 3
//Output: true

//Input: nums = [1,2,3,1,2,3], k = 2
//Output: false

import java.util.*;
public class Contains_Duplicate {
    public static boolean isDuplicate(int arr[],int k){
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int num = arr[i];
            if(map.containsKey(num)){
                if(i-map.get(num)<=k){
                    return true;
                }
            }
        map.put(num,i);

        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the array:");
        int size=sc.nextInt();
        System.out.println("Enter the array elements:");
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the k:");
        int k=sc.nextInt();

System.out.println(isDuplicate(arr,k));
    }
}
