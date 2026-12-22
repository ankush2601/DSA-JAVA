package Pattern;

import java.util.Scanner;

public class Triangle_Pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row=sc.nextInt();
        for(int i=0;i<=row;i++){
            for(int j=1;j<=row-i+1;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
