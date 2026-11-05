package Elementary_Sheet04;
import java.util.*;
public class NambiarNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int  num=sc.nextInt();
        String ans ="";
        String s = String.valueOf(num);  //int to string
        int i=0;
        while(i<s.length()){
            int first = s.charAt(i)-'0';
            int sum = 0;
            boolean isOdd=first%2==1;
            while(i<s.length()){
                sum+=s.charAt(i)-'0';
                if((sum%2==1)!=isOdd){
                    i++;
                    break;
                }
                i++;
            }
            ans=ans+sum;
        }
        System.out.println(ans);

    }
}
