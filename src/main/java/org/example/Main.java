package org.example;

// The Client
public class Main {
    public static void main(String[] args) {

        Calculator calculator = new Calculator(); // Receiver
        Invoker invoker = new Invoker(); // Invoker

        // Execute commands based on the scenario

        System.out.println("--- Initial Total: " + calculator.getTotal() + " ---");

        // 1+1=2 (Starting from 0)
        invoker.execute(new AddCommand(calculator, 1)); // ConcreteCommand
        invoker.execute(new AddCommand(calculator, 1));

        // 2*3 = 6
        invoker.execute(new MultiplyCommand(calculator, 3));

        // 6-2 = 4
        invoker.execute(new SubtractCommand(calculator, 2));

        // undo (Back to 6)
        invoker.undo();

        // 6/3 = 2
        invoker.execute(new DivideCommand(calculator, 3));

        System.out.println("--- Current Total: " + calculator.getTotal() + " ---"); // Should be 2

        // --- Demonstrate further undo/redo ---

        // Undo 6/3=2 (Back to 6)
        invoker.undo();
        System.out.println("--- Total after undo: " + calculator.getTotal() + " ---"); // Should be 6

        // Redo 6/3=2 (Back to 2)
        invoker.redo();
        System.out.println("--- Total after redo: " + calculator.getTotal() + " ---"); // Should be 2

        // Undo 6/3=2 (Back to 6)
        invoker.undo();
        // Undo 6-2=4 (Back to 4) - Wait, no, undo of (6-2) is 6.
        // Let's trace back:
        // undo 6/3=2 -> total 6
        // undo 6-2=4 -> total 6 (this was an undo of subtract, so it adds 2) -> Wait, no.
        // Let's re-trace
        // Stack: [Add 1], [Add 1], [Mul 3], [Sub 2], [Div 3]
        // undo Div 3 -> total 6. undoStack: [Add 1], [Add 1], [Mul 3], [Sub 2]. redoStack: [Div 3]
        invoker.undo(); // Undoes Sub 2 (total 6 -> 4). undoStack: [Add 1], [Add 1], [Mul 3]. redoStack: [Div 3, Sub 2]
        System.out.println("--- Total after 2nd undo: " + calculator.getTotal() + " ---"); // Should be 4

        // Execute a new command, clearing redo stack
        System.out.println("--- Executing new command ---");
        invoker.execute(new AddCommand(calculator, 20)); // 4 + 20 = 24
        System.out.println("--- Total after new command: " + calculator.getTotal() + " ---"); // Should be 24

        // Try to redo (should be empty)
        invoker.redo();
        System.out.println("--- Final Total: " + calculator.getTotal() + " ---"); // Should still be 24

    }
}