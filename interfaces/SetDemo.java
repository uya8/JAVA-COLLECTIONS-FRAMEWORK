
import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {

        Set<String> clubMembers = new HashSet<>();

        clubMembers.add("Abel");
        clubMembers.add("Hana");
        clubMembers.add("Meron");
        clubMembers.add("Abel");

        System.out.println("Club members: " + clubMembers);

        System.out.println("Total unique members: " + clubMembers.size());

        clubMembers.remove("Hana");

        System.out.println("After removal: " + clubMembers);
    }
}
