package RecursionPart_01;

import java.util.Scanner;
//factorial of the number

public class Basics01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int c =sc.nextInt();

     System.out.println("Fact: "+print(c));
    }
    public static int print(int c){
        //base case
        if(c==0){
            return 1;
        }
        int x =print(c-1);
        return c*x;
    }
}
