package BinarySearch;

import java.util.*;

public class Nth_root_of_Number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int num=sc.nextInt();

        System.out.println("Which root you want to find: ");
        int root =sc.nextInt();

        //call function
        int ans=find_nth_root(root,num);

        if(ans!=-1)
            System.out.println(root+" root of "+num+" is: "+ans);
        else
            System.out.println("Not found");


//        if(num==0){
//            System.out.println("No root of num is Present.");
//        }
//        else{
//            for(int i=1;i<num;i++){
//                int ans=(int)Math.pow(i,root);
//                if(ans==num){
//                    System.out.println(root+" of the "+num+" is: "+i);
//                    break;
//                }
//                else if(ans<num){
//                    continue;
//                }
//                else {
//                    System.out.println(root+" root is not present of "+num);
//                    break;
//                }
//            }
//        }

    }
    //function to find the nth root of the a number
    public static int find_nth_root(int root,int num){
        if(num==0) return 0;
        if(num==1){
            return 1;
        }
        int low=1,high=num;
        while(low<=high){
            int mid=low+(high-low)/2;
            int val=(int)Math.pow(mid,root);
            if(val==num){
                return mid;
            }
            if(val<num){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
return -1;
    }
}
