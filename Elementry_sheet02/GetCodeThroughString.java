package Elementry_sheet02;

import java.util.Scanner;

public class GetCodeThroughString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String input1=sc.nextLine();
        System.out.println(getCode(input1));
    }
    public static int getCode(String input1){
        String arr[]=input1.trim().split(" ");
        int count=0;
        for(int i=0;i<arr.length;i++){
            count+=arr[i].length();
        }

        while(count>=10){
            int sum=0;
            while(count!=0 ){
                int ld=count%10;
                sum+=ld;
                count/=10;
            }
            count=sum;
        }
        return count;

    }
}
