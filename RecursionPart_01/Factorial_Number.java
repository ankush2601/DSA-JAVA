package RecursionPart_01;

import java.util.Scanner;

public class Factorial_Number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n=sc.nextInt();
        System.out.println("Factorial of "+n+" is: "+fact(n));
    }
    public static int  fact(int n){
        if(n==0 ||n==1)
            return 1;
        int ans=n*fact(n-1);
        return ans;
    }
}
