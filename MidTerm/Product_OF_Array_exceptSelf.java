package MidTerm;
import java.util.Scanner;
public class Product_OF_Array_exceptSelf {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int suffix[]=new int[n];
        suffix[n-1]=1;
        for(int i=n-2;i>=0;i--){
            suffix[i]=nums[i+1]*suffix[i+1];
        }
        int prefix=1;
        for(int i=1;i<n;i++){
            nums[i]=prefix*suffix[i+1];
            prefix=prefix*nums[i];
        }
        for(int i=0;i<n;i++) {
            System.out.print(nums[i]+" ");
        }

        }
}
