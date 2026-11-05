package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Queue_Reversal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i < 5; i++){
            q.add(sc.nextInt());
        }

        Stack<Integer> st = new Stack<>();  //add from q to st
        while(!q.isEmpty()){
            st.push(q.poll());
        }
        //add from stack to Queue
        while(!st.isEmpty()){
            q.offer(st.pop());
        }

        //print
        while(!q.isEmpty()){
            System.out.print(q.poll()+" ");
        }
    }
}
