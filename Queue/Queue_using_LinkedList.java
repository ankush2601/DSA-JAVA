package Queue;
public class Queue_using_LinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Queue class
    static class Queue {
        Node head = null;
        Node tail = null;

        // Check if queue is empty
        public boolean isEmpty() {
            return head == null;
        }

        // Enqueue (Insert)
        public void enqueue(int data) {
            Node newNode = new Node(data);

            if (isEmpty()) {
                head = tail = newNode;
                return;
            }

            tail.next = newNode;
            tail = newNode;
        }

        // Dequeue (Delete)
        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int front = head.data;

            // If only one element
            if (head == tail) {
                head = tail = null;
            }
            else {
                head = head.next;
            }

            return front;
        }

        // Peek (Front element)
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            return head.data;
        }

        // Display queue
        public void display() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return;
            }

            Node temp = head;

            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Queue q = new Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.print("Queue: ");
        q.display();

        System.out.println("Dequeued: " + q.dequeue());

        System.out.print("Queue: ");
        q.display();

        System.out.println("Front: " + q.peek());
    }
}