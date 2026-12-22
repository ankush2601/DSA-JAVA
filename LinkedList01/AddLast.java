package LinkedList01;

import java.util.LinkedList;

public class AddLast {
    public static class Node{
        int data ;
        Node next;

        //constructor
        public Node (int data){
            this.data=data;
            this.next=null;
        }

    }
    public static Node head;
    public static Node tail;
    public void addLast(int data){
        /// step 1 = create a new node
        Node newNode = new Node(data);
        if(head == null){
            head=tail=newNode;
        }

        //step2 => make tail's point towards new node
        tail.next=newNode;

        // step3 => new node = tail;
        newNode=tail;
    }
    public static  void main(String[] args){
        LinkedList ll= new LinkedList();
        ll.addLast(2);
        ll.addLast(1);
        ll.addLast(4);
    }

}
