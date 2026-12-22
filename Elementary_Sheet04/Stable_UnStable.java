package Elementary_Sheet04;

import java.util.Scanner;

public class Stable_UnStable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //take 5 input
        int arr[] = new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int s = 0, u = 0;
        for (int x : arr) {
            if (isStable(x)) {
                s += x;
            } else {
                u += x;
            }
        }
        System.out.println("Password:"+(s-u));
    }

    public static boolean isStable(int num){
        int fre[]=new int[10];
        while(num>0){
            int ld = num%10;
            fre[ld]++;
            num/=10;

        }
        int firstFre=0;
        for(int f:fre){
            if(f!=0){
                firstFre=f;
                break;
            }
        }
        for(int x:fre){
            if(x!=0&& x!=firstFre){
                return false;
            }
        }
        return true;
    }
}
