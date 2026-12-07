
import java.util.Arrays;

public class IterableDemo {
    public static void main(String[] args) {

        Iterable<String> courses = Arrays.asList(
            "Java Programming",
            "Database Systems",
            "Computer Networks"
        );

        System.out.println("Available courses:");

        for (String course : courses) {
            System.out.println(course);
        }
    }
}
