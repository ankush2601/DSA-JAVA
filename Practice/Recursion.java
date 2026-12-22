package Practice;
import java.util.*;
public class Recursion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int num = Integer.MIN_VALUE;
     int arr[]={-1,-2,-31,-4,-5,23412};
     int s=0;
      f(num,s,arr);

    }

    public static void f(int max,int s,int arr[]){
        //base case
        if(s==arr.length){
            System.out.println("Max:"+max);
            return ;
        }
        max=Math.max(max,arr[s]);
        f(max,s+1,arr);
    }
}