
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {

        LinkedList<String> libraryBooks = new LinkedList<>();

        libraryBooks.add("Java Programming");
        libraryBooks.add("Computer Networks");
        libraryBooks.add("Database Systems");

        System.out.println("Library books: " + libraryBooks);

        libraryBooks.addFirst("Mathematics");
        libraryBooks.addLast("Software Engineering");

        System.out.println("After adding books: " + libraryBooks);

        System.out.println("First book: " + libraryBooks.getFirst());
        System.out.println("Last book: " + libraryBooks.getLast());

        libraryBooks.removeFirst();

        System.out.println("After removing first book: " + libraryBooks);
    }
}
