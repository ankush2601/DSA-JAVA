package LinkedList01;

import java.util.LinkedList;
import java.util.Scanner;

public class AddFirst {
    public static class Node{
        int data ;
        Node next;

        //constructor
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
public static Node head;
public static Node tail;

public void addFirst(int data){
    // step1 => create new node
    Node newNode = new Node(data);

    if (head==null){
        head = tail=newNode;
        return;
    }

    // step2 -> newNode next= head
    newNode.next=head;  //link

    //step3 => head =newNode
    head = newNode;
    
}
public void printLinkedList(int data,Node temp){
    Node tp=head;
    while(tp.next!=null){
        System.out.print(tp.data);
        temp=temp.next;
    }
}

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    Node ll2=new Node(4);
    LinkedList ll= new LinkedList();
    ll.addFirst(45);
    int i=4;
    while(i>0){
        System.out.print("Enter number");
        ll.addLast(sc.nextInt());
    }

}
}
