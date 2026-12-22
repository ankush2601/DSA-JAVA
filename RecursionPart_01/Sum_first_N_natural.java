package RecursionPart_01;

import java.util.*;

public class Sum_first_N_natural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the last number till sum calculate: ");
        int n = sc.nextInt();
        System.out.println(sum1toN(1,n));
    }
    public static int sum1toN(int i,int n){

        //base case
        if(i==n){
            return 0;
        }
      //  ans+=sum1toN(i+1,n);
        return n+sum1toN(i+1,n);
    }
}