package HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Methods_HashMap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<4;i++){
            map.put(i,sc.nextInt());
        }
        System.out.println(map);
        System.out.println("Enter the target:");
        int tar=sc.nextInt();

    }

}
