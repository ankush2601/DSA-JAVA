package Queue;

import java.util.*;
public class Stack_using_Deque {
    static class Stack{
        Deque<Integer> deque = new LinkedList<>();

        //push()
        public void push(int data){
            deque.addLast(data);
            return;
        }
        //pop()
        public int pop(){
            return deque.removeLast();
        }

        //peek()
        public int peek(){
            return deque.getLast();
        }

    }
    public static void main(String[] args){
        Stack s = new Stack();

        for(int i = 1; i <= 5; i++){
            System.out.println("Push: "+i);
            s.push(i);
        }

        //peek element in the stack
        System.out.println("Peek element is: "+s.peek());

        //pop()
        System.out.println("Pop: "+s.pop());
    }
}
