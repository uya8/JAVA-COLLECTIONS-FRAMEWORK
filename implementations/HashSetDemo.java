
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<String> registeredCourses = new HashSet<>();

        registeredCourses.add("Java Programming");
        registeredCourses.add("Database Systems");
        registeredCourses.add("Computer Networks");
        registeredCourses.add("Java Programming");

        System.out.println("Registered courses: " + registeredCourses);

        System.out.println("Total unique courses: " + registeredCourses.size());

        registeredCourses.remove("Database Systems");

        System.out.println("After removing a course: " + registeredCourses);

        System.out.println("Is Java registered? " +
                registeredCourses.contains("Java Programming"));
    }
}
