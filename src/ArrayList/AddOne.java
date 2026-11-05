package ArrayList;
import java.util.*;
public class AddOne {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       ArrayList<Integer>l1=new ArrayList<>();
       for(int i=0;i<3;i++){
           int ele=sc.nextInt();
           l1.add(ele);
       }

       int n=0;
       for(int i=0;i<l1.size();i++){
            n*=10+l1.get(i);

       }
       n=n+1;
       String s = String.valueOf(n);

       for(int i=0;i<s.length();i++){
           l1.set(i,s.charAt(i)-'0');
       }
       System.out.println(l1);
    }
}
