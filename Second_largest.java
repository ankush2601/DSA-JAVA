//Find the 2nd,3rd and other largest element
//import java.util.*;
//public class Second_largest {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        // Input array size
//        System.out.print("Enter the size of array: ");
//        int n = sc.nextInt();
//
//        int arr[] = new int[n];
//
//        // Input array elements
//        System.out.println("Enter " + n + " elements:");
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//
//        // Sorting array in descending order
//        Arrays.sort(arr);
//
//        // Largest will be at last index
//        int largest = arr[n - 1];
//        int second = -1
//        int third = -1;
//
//        // Find second largest (different from largest)
//        for (int i = n - 2; i >= 0; i--) {
//            if (arr[i] != largest) {
//                second = arr[i];
//                break;
//            }
//        }
//
//        // Find third largest (different from second)
//        for (int i = n - 2; i >= 0; i--) {
//            if (arr[i] != largest && arr[i] != second) {
//                third = arr[i];
//                break;
//            }
//        }
//
//        // Output results
//        if (second == -1) {
//            System.out.println("No second largest element.");
//        } else {
//            System.out.println("Second largest: " + second);
//        }
//
//        if (third == -1) {
//            System.out.println("No third largest element.");
//        } else {
//            System.out.println("Third largest: " + third);
//        }
//     }
//}





// Another  Approach for finding the nth largest element
//import java.util.*;
//public class Second_largest{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int mf=Integer.MIN_VALUE;           //first max
//        int ms=Integer.MIN_VALUE;           //second max

//        int n = sc.nextInt();       //size of array
//        int arr[] = new int[n];
//        for(int e =0;e<n;e++){
//            arr[e]=sc.nextInt();
//        }
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]>mf){
//                mf=arr[i];
//            }
//        }
//        for(int j=0;j<arr.length;j++){
//            if (arr[j]>ms &&  arr[j]<mf){
//                ms = arr[j];
//            }
//        }
//        System.out.println("First topper: "+mf+" second topper: "+ms);
//




//find the largest element using the single loop
import java.util.*;
public class Second_largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //size of array
        int ft = Integer.MIN_VALUE;
        int tt = Integer.MIN_VALUE;
        int st = Integer.MIN_VALUE;
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }
        for (int i = 0; i < n; i++) {
            if (arr[i] > ft) {
                tt = st;
                st = ft;
                ft = arr[i];
            } else if (arr[i] > st) {
                tt = st;
                st = arr[i];


            } else if (arr[i] > tt) {
                tt = arr[i];
            }
        }
        System.out.println("First Largest: "+ft+" Second Largest: "+st+" third largest: "+tt);
    }
}


