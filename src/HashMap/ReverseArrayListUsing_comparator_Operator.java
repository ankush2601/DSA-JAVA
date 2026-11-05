package HashMap;

//Question: reverse the arraylist using the comparator operator

import java.util.*;

public class ReverseArrayListUsing_comparator_Operator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // take array of integer
        Integer arr[]=new Integer[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        //convert into the list of the integer
        ArrayList<Integer>list=new ArrayList<>(Arrays.asList(arr));

        //Now use comparator operator to reverese the string

        Collections.sort(list,(a,b)->{
            return b-a;
        });
        for(int x:list){
            System.out.print(x+" ");
        }

    }
}
