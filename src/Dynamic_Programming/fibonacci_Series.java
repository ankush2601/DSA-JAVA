package Dynamic_Programming;

import java.util.Scanner;

public class fibonacci_Series {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int ans = fib(num);
        System.out.println(ans);
    }

    public static int fib(int n){
        //base case
        if(n <= 1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
}
