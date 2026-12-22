package RecursionPart_02;

import java.util.ArrayList;
import java.util.Scanner;

public class SubSequence {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=sc.nextInt();//
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer>list=new ArrayList<>();
        print(0,list,arr,n);
    }
    public static void print(int ind,ArrayList<Integer>list,int arr[],int n){
        //base case
        if(ind>=n){
//            for(int i=0;i<n;i++){
//                System.out.print(list.get(i)+" ");
//            }
            System.out.println(list);
            return ;
        }
        list.add(arr[ind]); //take
        print(ind+1,list,arr,n);

        //not take
        list.remove(arr[ind]);
        print(ind+1,list,arr,n);

    }
}
