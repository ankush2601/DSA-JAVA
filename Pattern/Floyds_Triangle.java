package Pattern;

import java.util.Scanner;
//1
//2 3
//4 5 6
//7 8 9 10
//public class Floyds_Triangle {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row=sc.nextInt();
//        int a=1;
//        for(int i=1;i<=row;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(a++ +" ");
//            }
//            System.out.println();
//        }
//    }
//}



//1
//0 1
//1 0 1
//0 1 0 1
//public class Floyds_Triangle {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row = sc.nextInt();
//        for(int i=1;i<=row;i++){
//            for(int j=1;j<=i;j++){
//                if(i%2!=0){
//                    if(j%2!=0){
//                    System.out.print(1+" ");
//                    }
//                    else{
//                        System.out.print(0+" ");
//                    }
//                }
//                else if(i%2==0){
//                    if(j%2!=0){
//                        System.out.print(0+" ");
//                    }
//                    else{
//                        System.out.print(1+" ");
//                    }
//                }
//            }
//            System.out.println();
//        }
//    }
//}




//method 2
//public class Floyds_Triangle {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int row = sc.nextInt();
//        for(int i=1;i<=row;i++){
//            for(int j=1;j<=i;j++){
//               if((i+j)%2==0) System.out.print(1+" ");
//               else System.out.print(0+" ");
//            }
//            System.out.println();
//        }
//    }
//}



//1
//1 3
//1 3 5
//1 3 5 7
public class Floyds_Triangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        for(int i=1;i<=row;i++){
            int a=1;
            for(int j=1;j<=i;j++){
               System.out.print(a+" ");
               a=a+2;
            }
            System.out.println();
        }
    }
}