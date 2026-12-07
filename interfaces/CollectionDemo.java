
import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo {
    public static void main(String[] args) {

        Collection<String> students = new ArrayList<>();

        students.add("Abel");
        students.add("Hana");
        students.add("Meron");

        System.out.println("Registered students: " + students);

        students.remove("Hana");

        System.out.println("After removing Hana: " + students);

        System.out.println("Total students: " + students.size());
    }
}
