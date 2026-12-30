import java.util.*;

public class CustomerQueue {
    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();

        // Add customers
        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        // Add at beginning
        queue.addFirst("Kumar");
        System.out.println("After addFirst: " + queue);

        // Add at end
        queue.addLast("Priya");
        System.out.println("After addLast: " + queue);

        // Display first and last
        System.out.println("First Customer: "
                + queue.peekFirst());

        System.out.println("Last Customer: "
                + queue.peekLast());

        // Serve next customer
        String served = queue.poll();

        System.out.println("Served Customer: " + served);
        System.out.println("Queue: " + queue);

        // Remove last customer
        if (!queue.isEmpty()) {
            System.out.println("Removed Last: "
                    + queue.removeLast());
        }

        System.out.println("Queue: " + queue);

        // Search customer
        System.out.println("Is Arun present? "
                + queue.contains("Arun"));

        // Display remaining customers
        System.out.println("Remaining Customers: " + queue);

        // Check empty
        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue is not empty");
        }
    }
}
