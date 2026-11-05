import java.util.*;
public class Sum_NaturalNum_1toN {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int a=1;
        System.out.print("Sum from 1 to "+num+" is: "+sum(1,num));
    }
    public static int sum(int a,int num){
        if(a==num){
            return num;
        }
        System.out.print(a+" ");
        System.out.println();
        int ans = a+sum(a+1,num);
        return ans;
    }
}