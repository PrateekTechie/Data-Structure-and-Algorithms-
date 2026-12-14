import java.util.*;

public class reversed {
    public static void reverse(node head) {
        node prev = null;
        node curr = head;
        node next;

        while (curr != null) {
            curr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        head = prev;
    }

    public static void main(String args[]) {
        LinkedList LL = new LinkedList();
        ll.addfirst(2);
        ll.addfirst(1);
        ll.addlast(4);
        ll.addlast(5);
        ll.add(2, 3);
        ll.print();
        // 1-2-3-4-5
        ll.reverse();
        ll.print();

    }
}