package Queue;


import java.util.*;
public class Queue_using_Deque {
    static class Queue{
        Deque<Integer> deque = new LinkedList<>();

        //add() or offer()
        public void add(int data){
            deque.addFirst(data);
            return;
        }
        //remove() or poll()
        public int removeFir(){
            return deque.removeFirst();
        }

        //front
        public int front(){
            return deque.getFirst();
        }

    }
    public static void main(String[] args){
        Queue q = new Queue();

        for(int i = 1; i <= 5; i++){
            System.out.println("addFirst: "+i);
            q.add(i);
        }

        //peek element in the stack
        System.out.println("Front element is: "+q.front());

        //remove
        System.out.println("Remove: "+ q.removeFir());

        //print queue

    }
}
