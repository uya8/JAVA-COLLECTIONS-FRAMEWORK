
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetDemo {
    public static void main(String[] args) {

        SortedSet<Integer> studentMarks = new TreeSet<>();

        studentMarks.add(78);
        studentMarks.add(92);
        studentMarks.add(65);
        studentMarks.add(85);
        studentMarks.add(78);

        System.out.println("Student marks: " + studentMarks);

        System.out.println("Lowest mark: " + studentMarks.first());

        System.out.println("Highest mark: " + studentMarks.last());

        System.out.println("Number of unique marks: " + studentMarks.size());
    }
}
