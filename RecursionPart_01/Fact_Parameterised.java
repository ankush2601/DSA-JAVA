package RecursionPart_01;

import java.util.Scanner;
//find the factorial of the number using the parameterised method
public class Fact_Parameterised {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int fact=1;
        fact(n,fact,n);

    }
    public static void fact(int i,int fact,int n){
        //base case
        int t=i;
        if(i<1){
            System.out.println("Factorial of "+n+" is:"+fact);
            return;
        }
      //  System.out.println(i+" "+fact);

        fact(i-1,fact*i,n);

    //    System.out.println(i+" "+fact);
    }
}
