package Bit_Manipulation;

import java.util.Scanner;

public class Swap_num_without_third_variable {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = 5;
        int b = 10;


        //swap
        a = a^b;
        b = a^b;   //b = a^b= (a^b)^b  = a;
        a = a^b;
        System.out.println("a: "+a);

        System.out.println("b: "+b);
    }
}
