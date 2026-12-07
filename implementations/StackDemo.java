
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {

        Stack<String> browserHistory = new Stack<>();

        browserHistory.push("Google");
        browserHistory.push("YouTube");
        browserHistory.push("GitHub");
        browserHistory.push("Online Library");

        System.out.println("Browser history: " + browserHistory);

        System.out.println("Current page: " + browserHistory.peek());

        browserHistory.pop();

        System.out.println("After going back: " + browserHistory);

        System.out.println("Top page now: " + browserHistory.peek());

        System.out.println("Is history empty? " + browserHistory.empty());
    }
}
