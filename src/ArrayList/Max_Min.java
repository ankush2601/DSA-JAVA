package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Max_Min {
    public static int max(ArrayList<Integer>list,int max,int max2){
        for(int i=0;i<list.size();i++){
            if(list.get(i)>max){
                max2=max;
                max=list.get(i);
                return max;
               // return max2;

            }
            else if(list.get(i)>max2 && max2<max){
                max2=list.get(i);
                return max2;
            }
        }
        return max2 ;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer>list = new ArrayList<>();
        int max=Integer.MIN_VALUE;
        int max2 = Integer.MAX_VALUE;
        for(int i=0;i<10;i++){
            int ele=sc.nextInt();
            list.add(ele);
        }

    }

}
