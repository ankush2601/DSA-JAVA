package RecursionPart_01;

import java.util.Scanner;

public class Basics {
static int n;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
          n=sc.nextInt();
       // print(1);        //x=1
        print_1ton(1);
    }

    public static void print_1ton(int x){
        if(x>n) {
           return ;
        }

        System.out.print(x + " ");
        print_1ton(x+1);
        System.out.print(x-1+" ");
    }
}
