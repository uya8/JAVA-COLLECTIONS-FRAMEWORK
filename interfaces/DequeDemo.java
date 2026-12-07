
import java.util.ArrayDeque;
import java.util.Deque;

public class DequeDemo {
    public static void main(String[] args) {

        Deque<String> assignments = new ArrayDeque<>();

        assignments.addFirst("Java Assignment");
        assignments.addLast("Database Project");
        assignments.addFirst("Math Exercise");

        System.out.println("My assignments: " + assignments);

        System.out.println("First assignment: " + assignments.peekFirst());

        assignments.removeLast();

        System.out.println("After removing last: " + assignments);
    }
}
