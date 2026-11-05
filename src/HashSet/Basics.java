package HashSet;
import java.util.*;
public class Basics {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> st1 = new HashSet<>();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            st1.add(sc.nextInt());
        }
        System.out.println(st1);
        if(st1.contains(1)){
            System.out.println("Contains 1");
        }
        else{
            System.out.println("Not contains ");
        }
       st1.add(10);
        System.out.println(st1);

            st1.remove(10);
            System.out.println(st1);

            for(int x:st1){
                System.out.print(x+"->");
            }
    }


}
