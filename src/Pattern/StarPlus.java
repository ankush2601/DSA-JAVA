package Pattern;

import java.util.Scanner;

public class StarPlus {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int mid=(row/2)+1;
        for(int i=1;i<=row;i++){
            for(int j=1;j<=row;j++){
                if(i==mid || j==mid){


                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");

                }
            }
            System.out.println();
        }
    }
}
