package RecursionPart_01;

import java.util.Scanner;

public class Questions {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name: ");
        String s = sc.nextLine();

        System.out.println("Enter the count value: ");
        int count=sc.nextInt();
        print_name(s,count);        //function to print name five times

        //function to print the integer form 1  to N;
        print_1_to_N(count);
    }

    //function to print name 5 times
    public static void print_name(String s ,int count){
        //base case
        int temp =count;
        //base case
        if(temp==0){
            return ;
        }
        System.out.println(s);
        print_name(s,temp-1);

    }

    //function to print linearly from 1 to N;
    public static void print_1_to_N(int count){
        int temp=count;
        if(temp==0){
            System.out.println();
          //  return;
        }

        print_1_to_N(temp--);
        System.out.println(temp);
        return ;
    }

    //fuction to
}
