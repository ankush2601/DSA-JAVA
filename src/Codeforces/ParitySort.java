import java.util.*;
public class ParitySort{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr= new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++){
            boolean isEven = true;
            if(arr[i]%2 != 0){
                isEven = false;
            }
            for(int j = i+1; j < n; j++){
                if(isEven == false){
                    if(arr[j] % 2 != 0 && arr[i] > arr[j]){ //for odd elements
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                    continue;
                }
                //for even cases
                if(arr[j] % 2 == 0 && arr[j] < arr[i]){
                    int t = arr[i];
                    arr[i] = arr[j];
                    arr[j] = t;
                }

            }
        }
        
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
     }
}