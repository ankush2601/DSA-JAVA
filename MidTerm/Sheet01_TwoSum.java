package MidTerm;

import java.util.Scanner;

public class Sheet01_TwoSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();

        }
        System.out.println("Enter the target:");
        int t=sc.nextInt();
        boolean isPre=false;
        int n1=-1;
        int n2=-1;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==t){
                    n1=i;
                    n2=j;
                    isPre=true;
                }
            }
            if(isPre==true){
                System.out.println(n1+" "+n2);
                break;
            }
        }
    }
}
