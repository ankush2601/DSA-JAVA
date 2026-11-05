package ArrayList;
import java.util.*;
public class ElementBetRange {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<10;i++){
            int ele=sc.nextInt();
            if(ele>=0 && ele<10){
                list.add(ele);
            }
        }
        System.out.println(list);
    }

}
