package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ReverseList {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<5;i++){
            int ele=sc.nextInt();
            list.add(ele);
        }
        int left =0;
        int right =list.size()-1;
        System.out.println("Original list:"+list);
        while(left<right){
            int temp=list.get(left);
            list.set(left,list.get(right));
            list.set(right,temp);
            left++;
            right--;
        }
        System.out.println("Reversed list:"+list);
    }
}
