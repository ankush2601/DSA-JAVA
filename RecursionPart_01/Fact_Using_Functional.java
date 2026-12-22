package RecursionPart_01;

import java.util.Scanner;

public class Fact_Using_Functional {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Factorial of "+n+" is:"+fact(n));
    }
    public static int fact(int n){
        //base case
        if(n==1){
            return 1;
        }
        return n*fact(n-1);
    }
}
