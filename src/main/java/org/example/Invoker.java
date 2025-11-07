package org.example;

import java.util.Stack;

// The Invoker
public class Invoker {
    private final Stack<Command> undoStack = new Stack<>();
    private final Stack<Command> redoStack = new Stack<>();

    public void execute(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear(); // A new command clears the redo history
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            Command command = undoStack.pop();
            command.undo();
            redoStack.push(command);
            System.out.println("--- Undone operation ---");
        } else {
            System.out.println("--- Nothing to undo ---");
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            Command command = redoStack.pop();
            command.redo();
            undoStack.push(command);
            System.out.println("--- Redone operation ---");
        } else {
            System.out.println("--- Nothing to redo ---");
        }
    }
}