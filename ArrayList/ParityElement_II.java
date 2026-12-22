package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ParityElement_II {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        ArrayList<Integer>e=new ArrayList<>();
        ArrayList<Integer>o=new ArrayList<>();
     for(int x:arr){
         if(x%2==0){
             e.add(x);
         }
         else{
             o.add(x);
         }
     }
     int a=0;
     int b=0;
     for(int i=0;i<n;i++){
         if(i%2==0){
             arr[i]=e.get(a);
             a++;
         }

         else{
             arr[i]=o.get(b);
             b++;
         }
     }
        for(int x:arr){
            System.out.println(x+" ");
        }
    }
}
