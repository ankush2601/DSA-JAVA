package Pattern;

import java.util.Scanner;
//*
//* *
//* * *
//* * * *
//* * * * *


//public class Triangle_PatternPrinting {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        for(int i=0;i<row;i++){
//            for(int j=0;j<=i;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}
//


//1
//1 2
//1 2 3 4
//1 2 3 4 5
//public class Triangle_PatternPrinting {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        for(int i=1;i<=row;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(j+" ");
//            }
//            System.out.println();
//        }
//    }
//}


//A
//A B
//A B C
//A B C D
//A B C D E

//public class Triangle_PatternPrinting {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        for(int i=0;i<row;i++){
//            for(int j=0;j<=i;j++){
//                System.out.print((char)(j+65)+" ");
//            }
//            System.out.println();
//        }
//    }
//}

//
//public  class Triangle_PatternPrinting {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        for(int i=1;i<=row;i++){
//            for(int j=1;j<=i;j++){
//                if(i%2==0){
//                   System.out.print(j+" ");
//                }
//                else{
//                    System.out.print((char)(64+j)+" ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}



//* * * *
//* * *
//* *
//*

//
//public class Triangle_PatternPrinting{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        for(int i=1;i<=row;i++){
//
//            for(int j=1;j<=row-i+1;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}
//
//




//a b c d
//a b c
//a b
//a

public class Triangle_PatternPrinting{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row=sc.nextInt();
        for(int i=0;i<row;i++){
            for(int j=0;j<row-i;j++){
                System.out.print((char)(j+97)+" ");
            }
            System.out.println();
        }
    }
}













