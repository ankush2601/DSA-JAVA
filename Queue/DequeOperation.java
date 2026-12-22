package Queue;

import java.util.*;
import java.util.Scanner;

public class DequeOperation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //create deque
        Deque<Integer> d = new LinkedList<>();
        for(int i = 0; i < 5; i++){
            d.addFirst(i+1);
        }
        System.out.println(d);


        d.addFirst(10);    //10,5,4,3,2,1
        System.out.println(d);

        d.addLast(20);     //10,5,4,3,2,1,20
        System.out.println(d);

        System.out.println(d.getFirst());  //10
        System.out.println(d.getLast());   //20

        System.out.println("Peek element deleted: "+d.removeFirst());   //10
        System.out.println("Rear element deleted: "+d.removeLast());    //20
    }
}



