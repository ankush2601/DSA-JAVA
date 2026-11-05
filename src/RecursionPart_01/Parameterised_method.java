package RecursionPart_01;
//calculate the sum of the n numbers using the parameterised method;
import java.util.Scanner;

public class Parameterised_method {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;
        print_sum(num,sum);
    }
    //method to print the sum of the n natural numbers;
    public static void print_sum(int num,int sum){
        int temp=num;
        if(temp<1){
            System.out.println("Total sum is:"+sum);
               return;
        }
        print_sum(temp-1,sum+temp);
    }
}
