
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> studyMaterials = new ArrayList<>();

        studyMaterials.add("Java Notes");
        studyMaterials.add("Database Book");
        studyMaterials.add("Programming Exercises");

        System.out.println("Study materials: " + studyMaterials);

        studyMaterials.add(1, "Networking Notes");

        System.out.println("After adding a material: " + studyMaterials);

        System.out.println("Material at index 0: " + studyMaterials.get(0));

        studyMaterials.remove("Database Book");

        System.out.println("Final materials: " + studyMaterials);
    }
}
