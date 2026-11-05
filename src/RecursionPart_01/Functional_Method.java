package RecursionPart_01;

import java.awt.desktop.SystemSleepEvent;
import java.util.Scanner;
 //sum of first n natural numbers
public class Functional_Method {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Total sum is:"+f_sum(n));
    }
    public static int f_sum(int n){
        //base case
        if(n==1){
            return 1;
        }
        return n+f_sum(n-1);
    }
}
