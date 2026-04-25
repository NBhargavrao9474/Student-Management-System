
import java.util.LinkedList;
import java.util.Queue;

public class tickets1 {
    public static void main(String[] args) {
        Queue<String> tickets = new LinkedList<>();
        tickets.offer("PASSENGER 1");
        tickets.offer("PASSENGER 2");
        tickets.offer("PASSENGER 3");
        tickets.offer("PASSENGER 4");
        System.out.println("SERVING: " + tickets.poll());
        System.out.println("REMAINING IN LINE: " + tickets);
    }
    
}
