package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Queue_Collection {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < 5; i++){
            System.out.println("Enter value");
            q.add(sc.nextInt());
        }

        while(!q.isEmpty()){
            System.out.println(q.peek());

            q.remove();
        }
        System.out.println(q.peek());  //Empty Queue
    }
}
