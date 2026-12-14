import java.util.*;

public class segregateEvenOdd {

    static class Node {
        int data;
        Node next;

        Node(int d) {
            this.data = d;
            this.next = null;
        }
    }

    public static Node segregateEvenOdd(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node evenDummy = new Node(0);
        Node eventail = evenDummy;
        Node oddDummy = new Node(0);
        Node oddtail = oddDummy;
        Node curr = head;

        while (curr != null) {
            if (curr.data % 2 == 0) {
                eventail.next = curr;
                eventail = eventail.next;

            } else {
                oddtail.next = curr;
                oddtail = oddtail.next;
            }
            curr = curr.next;
        }
        oddtail.next = null;
        eventail.next = oddDummy.next;
        return evenDummy.next;

    }

    public static void main(String args[]) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Node result = segregateEvenOdd(head);
        while (result != null) {
            System.out.print(result.data + " ");
            result = result.next;
        }
    }
}
