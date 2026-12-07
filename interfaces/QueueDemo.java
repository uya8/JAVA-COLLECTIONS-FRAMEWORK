
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {

        Queue<String> studentLine = new LinkedList<>();

        studentLine.offer("Abel");
        studentLine.offer("Hana");
        studentLine.offer("Meron");

        System.out.println("Registration line: " + studentLine);

        System.out.println("Next student: " + studentLine.peek());

        studentLine.poll();

        System.out.println("After serving one student: " + studentLine);
    }
}
