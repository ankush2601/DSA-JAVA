package RecursionPart_01;

import java.util.Scanner;

public class Power_Linear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base:");
        int a = sc.nextInt();
        System.out.println("Enter the Exponent:");
        int b=sc.nextInt();

        System.out.print(a+" raised to power "+b+" is: "+pow1(a,b));

    }
    public static int pow(int a,int b){
        if(b==0) return 1;
        int ans=a*pow(a,b-1);
        return ans;
    }
    //method 2
    public static int pow1(int a,int b){
        if(b==0) return 1;
        int call=pow(a,b/2);
        if(b%2==0){
            return call*call;
        }
        else{
            return a*call*call;
        }
    }
}
