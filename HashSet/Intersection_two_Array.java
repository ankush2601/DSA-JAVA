package HashSet;

import java.util.*;


public class Intersection_two_Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first arr size:");
        int size = sc.nextInt();

         int arr1[] =new int[size];
        for(int i=0;i<size;i++){
            arr1[i]=sc.nextInt();

        }
        System.out.println("enter second arr size:");
        int size2=sc.nextInt();
        int arr2[]=new int[size2];
        for(int j=0;j<size2;j++){
            arr2[j]=sc.nextInt();

        }


        HashSet<Integer>set1=new HashSet<>();
        for(int i=0;i< arr1.length;i++){
            set1.add(arr1[i]);
        }

        HashSet<Integer>ans=new HashSet<>();
        for(int i=0;i<arr2.length;i++){
            if(set1.contains(arr2[i])){
                ans.add(arr2[i]);
            }
        }
        System.out.println(ans);
    }

}
