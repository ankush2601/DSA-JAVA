package RecursionPart_01;

import java.util.Scanner;

public class Multiple_Recursion_call {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n =sc.nextInt();
        int ans=fib(n);
        System.out.println("Required fib:"+fib(n));
    }
    public static int fib(int n){
        //base case
        if(n<=1){
            return n;
        }
        int last=fib(n-2);
        int slast=fib(n-1);
        return last+slast;
    }
}
