package LinkedList02;

public class Remove_Cycle {

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Creating a cycle
        head.next.next.next.next.next = head;

        detectCycle(head);

        // Print the list after removing the cycle
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    // Detect and remove cycle
    public static void detectCycle(Node head) {

        Node meetingPoint = isCycle(head);

        if (meetingPoint == null) {
            System.out.println("No cycle");
            return;
        }

        Node slow = head;
        Node fast = meetingPoint;
        Node prev = null;

        // Special case: cycle starts at head
        if (slow == fast) {
            while (fast.next != slow) {
                fast = fast.next;
            }
            fast.next = null;
            System.out.println("Cycle Removed");
            return;
        }

        // Find the starting node of the cycle
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        // Remove the cycle
        prev.next = null;
        System.out.println("Cycle Removed");
    }

    // Returns the meeting point if a cycle exists, otherwise null
    public static Node isCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return slow;
            }
        }

        return null;
    }
}

// Node class
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}