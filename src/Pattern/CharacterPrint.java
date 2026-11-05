package Pattern;

import java.util.Scanner;

//public class CharacterPrint {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//
//        int row=sc.nextInt();
//        for(int i=0;i<=row;i++){
//            for(int j=0;j<=row;j++){
//                System.out.print((j)+" ");
//            }
//            System.out.println();
//        }
//    }
//}


//A B C D
//A B C D
//A B C D
//A B C D

//public class CharacterPrint {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        char ch = sc.next().charAt(0);
//        int row=sc.nextInt();
//        for(int i=0;i<=row;i++){
//            for(int j=0;j<=row;j++){
//                System.out.print((char)(ch+j)+" ");
//            }
//            System.out.println();
//        }
//    }
//}


//  a b c d
//  a b c d
//  a b c d
//  a b c d
public class CharacterPrint{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row=sc.nextInt();
        for(int i=0;i<row;i++){
            for(int j=0;j<row;j++){
                System.out.print((char)(j+97)+" ");
            }
            System.out.println();
        }
    }
}