package ArrayList;
import java.util.*;
public class SumOFDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the digit:");
        int dig = sc.nextInt();
        String s=String.valueOf(dig);
        int sum=0;

        for(int i=0;i<s.length();i++){
            if(i%2!=0){
                sum+=s.charAt(i)-'0';
            }
        }
        System.out.println(sum);

    }
}
