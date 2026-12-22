package ArrayList;

import java.util.*;
import java.util.concurrent.Callable;

public class Attendence {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String>li=new ArrayList<>();
        for(int i=0;i<n;i++){
            li.add(sc.next());
        }

        //Collections.sort(li);
//        for(int i=1;i<li.size();i++){
//            String s1 =li.get(i);
//            String s2 =li.get(i-1);
//            if(s1.equals(s2)){
//                li.remove(i);
//                i--;
//            }
//        }
        System.out.println("Before removing the duplicates: "+li);
        Set<String>st = new HashSet<>(li);


            }



}
