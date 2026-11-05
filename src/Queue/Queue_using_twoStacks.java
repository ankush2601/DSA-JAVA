package Queue;

import java.util.Scanner;
import java.util.Stack;

public class Queue_using_twoStacks {
        public static  class Queue{
            static Stack<Integer> s1 = new Stack<>();
            static Stack<Integer> s2 = new Stack<>();
        //isEmpty
        public  static boolean isEmpty(){
            return s1.isEmpty();
        }
            //add
        public static void add( int data){
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            s1.push(data);
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        //remove
        public static int remove(){
            if(s1.isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return s1.pop();
        }

        //peek
        public static int peek(){
            if(s1.isEmpty()){
                System.out.println("Empty Queue");
                return -1;
            }
            return s1.peek();
        }
    public static void  main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue q = new Queue();
        q.add(5);
        q.add(7);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
        }
    }
}
