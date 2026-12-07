
import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {

        List<String> books = new ArrayList<>();

        books.add("Java Programming");
        books.add("Data Structures");
        books.add("Computer Networks");
        books.add("Java Programming");

        System.out.println("Library books: " + books);

        System.out.println("First book: " + books.get(0));

        books.remove("Computer Networks");

        System.out.println("After removal: " + books);
    }
}
