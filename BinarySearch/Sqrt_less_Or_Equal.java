package BinarySearch;

import java.util.Scanner;

public class Sqrt_less_Or_Equal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:  ");
        int num =sc.nextInt();
        int ans =sqrt(num);
        System.out.println("SQRT of the number less than equal to the number is:"+ans);
    }
    public static int sqrt(int num){      //function to find the sqrt of the number
        if(num==0) return 0;
        int low=1;
        int ans=1;
        int high=num;
        while(low<=high){
            long mid=low+(high-low)/2;
            long val=mid*mid;          //bcz of the overflowing
            if(val<=num){
                ans=(int)mid;          //long to int
                low=(int )mid+1;

            }
            else{
                high=(int )mid-1;
            }

        }
        return ans;
    }


    }

