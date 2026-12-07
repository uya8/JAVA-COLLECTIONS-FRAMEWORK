import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet<Integer> assignmentScores = new TreeSet<>();

        assignmentScores.add(82);
        assignmentScores.add(95);
        assignmentScores.add(74);
        assignmentScores.add(88);
        assignmentScores.add(82);

        System.out.println("Assignment scores: " + assignmentScores);

        System.out.println("Lowest score: " + assignmentScores.first());

        System.out.println("Highest score: " + assignmentScores.last());

        assignmentScores.remove(74);

        System.out.println("After removing a score: " + assignmentScores);

        System.out.println("Scores above 80: " + assignmentScores.tailSet(80));
    }
}
