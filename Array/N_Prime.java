package Array;

import java.util.*;
public class N_Prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("How many prime number u want to get: ");
        int n = sc.nextInt();
        int num =2;
        int count=0;        //prime ki counting krne ke liye

        while(count<n){
            boolean isPrime=true;

            for(int i=2;i*i<=num;i++){
                if (num%i==0){
                    isPrime=false;
                    break;
                }
            }
            if (isPrime){
                System.out.print(num+" ");
                count++;
            }
            num++;
        }
    }
}

//
//import java.util.*;
//public class Array.N_Prime {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("How many prime number u want to get: ");
//        int n = sc.nextInt();
//        int num =2;
//        int count=0;
//        while(count<n){
//            //boolean isPrime=true;
//            int divisors=0;
//            for(int i=1;i<=num;i++){
//                if (num%i==0){
//                   // isPrime=false;
//                  //  break;
//                    divisors++;
//                }
//            }
//            if (divisors==2){
//                System.out.print(num+" ");
//                count++;
//            }
//            num++;
//        }
//    }
//}
