package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class SumofElem {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         ArrayList<Integer> list = new ArrayList<>();
         for(int i=0;i<10;i++){
             list.add(i*2+1);
         }
         int sum=0;
         for(int i=0;i<list.size();i++){
             sum+=list.get(i);
         }
         System.out.println(list);
         System.out.println("Sum of all elements is:"+sum);

     }

}
