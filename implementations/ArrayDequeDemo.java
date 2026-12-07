
import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {

        ArrayDeque<String> projectTasks = new ArrayDeque<>();

        projectTasks.addFirst("Design the project");
        projectTasks.addLast("Write Java code");
        projectTasks.addLast("Test the program");
        projectTasks.addFirst("Choose a project topic");

        System.out.println("Project tasks: " + projectTasks);

        System.out.println("First task: " + projectTasks.peekFirst());

        System.out.println("Last task: " + projectTasks.peekLast());

        projectTasks.removeFirst();

        System.out.println("After completing first task: " + projectTasks);

        projectTasks.removeLast();

        System.out.println("After removing last task: " + projectTasks);
    }
}
