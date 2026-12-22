package HashMap;

import java.util.HashMap;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sizse of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the target: ");
        int t = sc.nextInt();
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<n;i++){

            int rem=t-map.get(i);
            if(map.containsKey(rem)){

            }
        }
    }
}
