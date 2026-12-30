import java.util.*;

public class UndoEditor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();

        // Store actions in Vector
        actions.add("Type Hello");
        actions.add("Type Java");
        actions.add("Delete Word");
        actions.add("Bold Text");

        System.out.println("Original Actions: " + actions);

        // Push actions into Stack
        Stack<String> stack = new Stack<>();

        for (String action : actions) {
            stack.push(action);
        }

        System.out.println("Stack: " + stack);

        // Display most recent action
        System.out.println("Recent Action: " + stack.peek());

        // Undo operation
        if (!stack.empty()) {
            System.out.println("Undo Action: " + stack.pop());
        } else {
            System.out.println("Nothing to undo!");
        }

        System.out.println("After Undo: " + stack);

        // Add new action
        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();

        stack.push(newAction);

        System.out.println("After New Action: " + stack);

        // Search action
        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int position = stack.search(search);

        if (position != -1) {
            System.out.println("Action found at position: "
                    + position);
        } else {
            System.out.println("Action not found");
        }

        // Check empty
        if (stack.empty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Stack is not empty");
        }

        // Final display
        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);

        sc.close();
    }
}