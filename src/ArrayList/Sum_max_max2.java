package ArrayList;

import java.util.*;

public class Sum_max_max2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<10;i++){
            int ele=sc.nextInt();
            list.add(ele);
        }
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MAX_VALUE;
        for(int i=0;i<list.size();i++){
            if(list.get(i)>max1){
                max2=max1;
                max1= list.get(i);
            }
            else if(list.get(i)>max2 && max1>=max2){
                max2= list.get(i);
            }
        }
        System.out.println("First max:"+max1);
        System.out.println("Second max"+max2);
        int sm1=0;
        int sm2=0;
        while(sm1!=0){
            int ld1=max1%10;
            int ld2=max2%10;
            sm1+=ld1;
            sm2+=ld2;
            max1/=10;
            max2/=10;
        }
        System.out.println(sm1+" "+sm2);
    }
}
