
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {

        LinkedHashSet<String> workshopParticipants = new LinkedHashSet<>();

        workshopParticipants.add("Abel");
        workshopParticipants.add("Hana");
        workshopParticipants.add("Meron");
        workshopParticipants.add("Dawit");
        workshopParticipants.add("Abel");

        System.out.println("Workshop participants: " + workshopParticipants);

        System.out.println("Total participants: " + workshopParticipants.size());

        workshopParticipants.remove("Meron");

        System.out.println("After removing a participant: " + workshopParticipants);

        System.out.println("Is Hana registered? " +
                workshopParticipants.contains("Hana"));
    }
}
