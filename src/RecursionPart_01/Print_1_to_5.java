package RecursionPart_01;

import java.util.Scanner;

public class Print_1_to_5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        printName(n);
        System.out.println();
        print(n);
        System.out.println();

        print_1to_5(1,n);
    }
    public static void print(int a){

        if(a==0) {       //base case
            return;
        }
        System.out.println(a+"-");
        print(a-1);  //work

        System.out.print(a+" ");     //call
    }
    public static void printName(int n){
        //base case
        if(n==0){
            return;
        }
        //work
        System.out.println("Ankush Chauhan");
        //small problem
        printName(n-1);

    }
    public static void print_1to_5(int i,int n){
        if(i>n){       // base case
            return ;
        }
        //work
        System.out.print(i+"-->");

        //small work  recursice call
        print_1to_5(i+1,n);

    }
}
