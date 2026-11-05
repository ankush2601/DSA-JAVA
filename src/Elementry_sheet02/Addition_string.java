package Elementry_sheet02;

import java.util.Scanner;

public class Addition_string {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string input1:");
        String input1 = sc.next();

        System.out.println("Enter the string input2:");
        String input2 = sc.next();
System.out.println(sumString(input1,input2));

    }
    public static String sumString(String input1,String input2){
        int i=input1.length()-1;
        int j=input2.length()-1;
        int c=0;
        StringBuilder sb = new StringBuilder();
        while(i>=0||j>=0||c>0){
            int d1 = (i>=0)?input1.charAt(i)-'0':0;
            int d2= (j>=0)?input2.charAt(j)-'0':0;
            int sum=d1+d2+c;
            sb.append(sum%10);
            c=sum/10;
            i--;
            j--;
        }
        return sb.reverse().toString();
    }
}
