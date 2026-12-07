
import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {

        PriorityQueue<Integer> assignmentPriority = new PriorityQueue<>();

        assignmentPriority.offer(3);
        assignmentPriority.offer(1);
        assignmentPriority.offer(4);
        assignmentPriority.offer(2);

        System.out.println("Assignment priorities: " + assignmentPriority);

        System.out.println("Highest priority: " + assignmentPriority.peek());

        System.out.println("Processing assignments:");

        while (!assignmentPriority.isEmpty()) {
            System.out.println(assignmentPriority.poll());
        }

        System.out.println("All assignments processed!");
    }
}
