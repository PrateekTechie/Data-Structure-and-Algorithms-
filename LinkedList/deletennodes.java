import java.util.*;

public class deletenodes {
    public node Linkeddelete(node head, int m, int n) {
        node curr = head;
        while (curr != null) {
            for (int i = 1; i < m && curr != null; i++) {
                curr = curr.next;
            }
            if (curr == null) {
                break;
            }

            Node temp = curr.next;
            for (int i = 1; i <= n && temp != null; i++) {
                temp = temp.next;

            }
            curr.next = temp;
            curr = temp;
        }
        return head;

    }
}