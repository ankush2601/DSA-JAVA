package Pattern;

import java.util.Scanner;
//1 2 3 4
//1 2 3 4
//1 2 3 4
////1 2 3 4
//public class Basic_Patterns {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        for(int i=1;i<=row;i++){
//            for(int j=1;j<=row;j++){
//                System.out.print(j+" ");
//            }
//            System.out.println();
//        }
//    }
//}


//A B C D
//A B C D
//A B C D
//A B C D
//
//public class Basic_Patterns{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row =sc.nextInt();
//        for(int i=0;i<row;i++){
//            for(int j=0;j<row;j++){
//                System.out.print((char)(i+65)+" ");
//            }
//            System.out.println();
//        }
//    }
//}




//a a a a
//B B B B
//c c c c
//D D D D
public class Basic_Patterns{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row=sc.nextInt();
        for(int i=0;i<row;i++){
            for(int j=0;j<row;j++){
                if(i%2==0){
                    System.out.print((char)(i+97));
                }
                else{
                    System.out.print((char)(i+65));
                }
            }
            System.out.println();
        }
    }
}









