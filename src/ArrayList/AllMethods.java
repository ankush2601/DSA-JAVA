package ArrayList;

import java.util.*;

public class AllMethods {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //01 .add()
        ArrayList<Integer>li=new ArrayList<>();
        li.add(234);
        li.add(12);
        li.add(10);
        li.add(15);
        System.out.println(li);

        ArrayList<Integer>l2=new ArrayList<>();
        l2.add(1);
        l2.add(2);
        l2.add(3);
        l2.add(4);
        l2.add(5);


//.addAll()

        li.addAll(l2);
        System.out.println(li);
        System.out.println(l2);

//03  clear()   =>remove all item from the list
        l2.clear();

        System.out.println("List l2 after use of clear: "+l2);

//04 clone()
ArrayList num=(ArrayList)li.clone();
num.set(0,1234);
        System.out.println(li);
        System.out.println(num);


    }

}
