package Elementary_Sheet04;

import java.util.Scanner;

public class Find_Range_01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first element:");
        int a = sc.nextInt();

        System.out.println("Enter the second element");
        int b=sc.nextInt();

        System.out.println("Enter the third element:");
        int c = sc.nextInt();

        //a> b>c or a<b<c should be in this way

        System.out.println("Enter the range of the element");
        int n=sc.nextInt();

        System.out.print(a+","+b+","+c+",");
        int dif1=b-a;
        int dif2=c-b;
        int sum=c;
        for(int i=3;i<n;i++){
            if(i%2!=0){
                sum+=(b-a);
            }
            else{
                sum+=(c-b);
            }
            System.out.print(sum+",");
        }
        System.out.println();
        System.out.println("The "+n+"th element of the series is "+sum+".");


    }
}
