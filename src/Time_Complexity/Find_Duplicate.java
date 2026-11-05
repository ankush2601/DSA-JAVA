package Time_Complexity;

import java.util.Scanner;
//
//public class Find_Duplicate {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int size=sc.nextInt();
//        int arr[]=new int[size+1];
//        for(int i=0;i<=size;i++){
//            arr[i]=sc.nextInt();
//        }
//        for(int i=0;i<size;i++){
//            for(int j=i+1;j<size;j++){
//                if(i==j){
//                    System.out.println("Duplicate is: "+i);
//                    break;
//                }
//
//            }
//        }
//    }
//}






//method 2
//by single loop only
//public class Find_Duplicate{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int size=sc.nextInt();
//        int arr[]=new int[size+1];
//
//        for(int i=0;i<=size;i++){
//            arr[i]= sc.nextInt();
//        }
//
//        boolean flag[]=new boolean[size+1];
//        for(int i=0;i<arr.length;i++){
//            int ele=arr[i];
//            if(flag[ele]==true){
//                System.out.println(i+" is the duplicate element.");
//                break;
//            }
//            else {
//
//                flag[ele] = true;
//            }
//        }
//    }
//}




//method 3 most optimized
public class Find_Duplicate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size+1];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int x:arr){
            sum+=x;
        }
        //first n elements sum
        int sum1=(size*(size+1))/2;
        int diff=sum-sum1;
        System.out.println("This is the duplicate ele:"+diff);
    }
}














