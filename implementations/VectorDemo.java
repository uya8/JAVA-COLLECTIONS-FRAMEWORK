
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {

        Vector<String> studentNames = new Vector<>();

        studentNames.add("Abel");
        studentNames.add("Hana");
        studentNames.add("Meron");

        System.out.println("Student names: " + studentNames);

        studentNames.add("Dawit");

        System.out.println("After adding a student: " + studentNames);

        System.out.println("First student: " + studentNames.get(0));

        System.out.println("Vector size: " + studentNames.size());

        System.out.println("Vector capacity: " + studentNames.capacity());

        studentNames.remove("Hana");

        System.out.println("After removal: " + studentNames);
    }
}
