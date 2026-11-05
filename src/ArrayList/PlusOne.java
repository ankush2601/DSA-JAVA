package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class PlusOne {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer>l1=new ArrayList<>();
        for(int i=0;i<3;i++){
            int ele=sc.nextInt();
            l1.add(ele);

        }
        int carry=1;
        for(int i=l1.size()-1;i>=0;i--){
           int sum=l1.get(i)+carry;
           l1.set(i,sum%10);
           carry =sum/10;
        }
        if(carry!=0){
            l1.add(0,carry);
        }
        System.out.println(l1);
    }

}
