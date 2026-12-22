import java.util.*;
public class SubArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[6];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                System.out.println(arr[j]);
            }
        }

    }
}
