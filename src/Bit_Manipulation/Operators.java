package Bit_Manipulation;

import java.util.Scanner;

public class Operators {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = 13;       //  13 = 1101
        int b = 7;          //7 = 0111

        //AND
        System.out.println(a & b);    // 13 & 7 = 5


        //OR
        System.out.println(a | b);     // 13 | 7 = 15

        //XOR
        System.out.println(a ^ b);     // 13 ^ b = 10   no of 1's = > odd then 1 otherwise 0


        //right  shift
        System.out.println(a >> 2);    // 13 >> 2 = 3

        //left shift
        System.out.println(a << 2);     //52


        System.out.println(~(a));   //-14
    }
}
