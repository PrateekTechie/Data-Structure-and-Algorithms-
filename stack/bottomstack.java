import java.util.*;

public class bottomstack {
    public static void pushAtBottom(Stack<Integer> s, int data) {
        Stack<Integer> S = new Stack<>();
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static void main(String args[]) {

    }

    Stack<Integer> s = new Stack<>();
    {
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtBottom(s, 4);
        while (!s.empty()) {
            System.out.println(s.peek());
            System.out.println(s.pop());
        }
    }

}