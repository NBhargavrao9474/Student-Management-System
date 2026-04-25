
import java.util.LinkedList;
import java.util.Queue;

public class quw {
    public static void main(String[] args) {
        Queue<Integer> num = new LinkedList<>();
        num.offer(12);
        num.offer(14);
        num.offer(16);
        num.offer(17);
        System.out.println("FROMT ELEMENT: "+ num.peek());
        System.out.println("" + num.poll());
    }
    
}
