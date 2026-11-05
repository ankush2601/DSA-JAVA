package Bit_Manipulation;

import java.util.Scanner;

public class Minimum_bit_flip_to_convert_a_number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int start = 10;         //1010
        int goal = 7;           //0111
        int ans = start ^ goal; //1101
        int count = 0;
        while(ans != 0){
            int dig = ans % 2;
            ans /= 2;
            if(dig == 1){
                count++;
            }

        }
        System.out.println(count);
    }
}
