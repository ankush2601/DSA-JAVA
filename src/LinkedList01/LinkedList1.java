package LinkedList01;

import java.util.Scanner;
public class LinkedList1{
    public class Node {
        int data;
        Node next;

        //constructor
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;      //create the head node
    public static Node tail;      //create the tail node
    public static int size;



    //new function to add first

    public  void addFirst(int data){
        //step 1 create new node
        Node newNode= new Node(data);
        size++;
        if(head==null){
            head =tail=newNode;
            return ;
        }
        //step 2 newNode's next = head
        newNode.next=head;

        //step3 head = newNode
        head=newNode;
    }


    //create the function to add the data in the last
    public void addLast(int data){
        size++;
        Node newNode = new Node(data);
        if(head==null){
            tail=head=newNode;
        }
        tail.next=newNode;
        tail=newNode;
    }

    //function to print the linkedlist
    public void print(){
        if(head==null){
            System.out.println("Linkedlist is the empty.");
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void add_Middle(int ind,int data){
        Node newNode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        if(ind==0){
            addFirst(data);
            return;
        }
        else{
            while(i<ind-1){
               temp=temp.next;
                i++;
            }
            newNode.next=temp.next;
            temp.next=newNode;
        }
    }
    public int removeFirst() {
        if (size == 0) {
            System.out.println("LL is Empty.");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }
    public int removeLast(){
       if(size==0){
           System.out.print("LL is Empty.");
           return Integer.MIN_VALUE;
       }
       else if(size==1){
           int val=head.data;
           head=tail=null;
           size=0;
           return val;
       }
        //previous node: i=size-2;
        Node pre=head;
       for(int i=0;i<size-2;i++){
           pre=pre.next;
       }
       int val=pre.next.data;
       pre.next=null;
       tail=pre;
       size--;
       return val;
    }
    public int iterativeSearch(int key){
        Node temp=head;
        int i=0;
        while(temp!=null){
            if(temp.data==key){
               return i;
            }
            temp=temp.next;
            i++;

        }
        //key not found
        return -1;
    }
    public void reverse(){
        Node prev=null;
        Node curr=head=tail;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
        }

    }

    public static void main(String args[]){
        Scanner  sc=new Scanner(System.in);
        LinkedList1 ll = new LinkedList1();

        //add first
        ll.print();

        ll.addFirst(2);
        ll.addFirst(5);

        ll.print();
        // addLast
        ll.addLast(1);
        ll.addLast(0);

        ll.print();

        //add in the middle at ind=2;
        ll.add_Middle(2,10);
        ll.print();

        ll.add_Middle(1,100);
        ll.print();

        ll.add_Middle(5,89);
        ll.print();

        ll.removeFirst();
        System.out.println("Size of the LinkedList is:"+ll.size);

        System.out.print("New LinkedList is =>:");
        ll.print();
System.out.print("LL after removing first");
System.out.println();
        ll.removeLast();
        ll.print();

System.out.println();
        System.out.print("LL after removing last.");
        ll.removeLast();
        ll.print();



        System.out.println("Which number you want to find in the LL:");
        int ele=sc.nextInt();
        int ind=0;

        Node temp=head;
        for(int i=0;i<ll.size;i++){
            if(temp.data==ele){
                System.out.println(i+1);

                break;
            }
            temp=temp.next;
        }

        System.out.println(ll.iterativeSearch(5));
        System.out.println(ll.iterativeSearch(1000 ));


        ll.reverse();
        ll.print();
    }
}