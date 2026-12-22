package RecursionPart_01;

import java.util.Scanner;

public class Print_N_to_1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int N=sc.nextInt();

        System.out.println("Number in descending order.");
        print_N_to_1(N,N);

        print_1_N(0,N);
    }
    public static void print_N_to_1(int i,int n){
        if(i<1){   //base case
            return;
        }
        // work
        System.out.print(i+" ");

        //recursice call
        print_N_to_1(i-1,n);
    }
    public static void print_1_N(int i,int n){
        if(i<0) {
        return;
        }
        System.out.print(i+" ");
        print_1_N(i+1,n);
    }
}
