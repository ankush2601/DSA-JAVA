package BinarySearch;

import java.util.Scanner;

public class Perfect_SQRT_Of_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int num = sc.nextInt();
        int ans = sqrt_num(num);    //we are taking output from the sqrt_num function
        if (ans != -1) {
            System.out.println("sqrt of the number is: " + ans);
        }
        else {
            System.out.println("Sqrt is not present of this number");
        }


    }

    public static int sqrt_num(int num) {
        if (num == 0) {
            return 0;
        }
        int low = 1, high = num;
        int ans = 1;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            long val = mid * mid;

            //base case
            if (val == num) {
                return (int) mid;
            }
            if (val <= num) {
                low = (int) mid + 1;
            } else {
                high = (int) mid - 1;
            }

        }
        return -1;
    }

}
