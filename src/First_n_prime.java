import java.util.*;
public class First_n_prime{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many prime numbers to print: ");
        int n = sc.nextInt();


        int count = 0;
        int num = 2;

        while (count < n) {
            boolean isPrime=true;
        //    int divisors = 0;
            // Count how many divisors num has
            for (int i = 2; i <= num; i++) {
                if (num % i == 0) {
                    // divisors++;
                    isPrime=false;
                    break;
                }
            }
            // If exactly 2 (1 and itself), it's prime
           // if (divisors == 2) {

            if(isPrime){
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
    }
}

