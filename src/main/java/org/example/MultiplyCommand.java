package org.example;

// A ConcreteCommand
public class MultiplyCommand implements Command {

    private final Calculator _calculator;
    private final int _operand;
    private int _previousTotal; // State for undo

    public MultiplyCommand(Calculator calculator, int operand) {
        _calculator = calculator;
        _operand = operand;
    }

    @Override
    public void execute() {
        _previousTotal = _calculator.getTotal(); // Save state *before* execution
        _calculator.Calculate(Operations.Multiply, _operand);
    }

    @Override
    public void undo() {
        _calculator.setTotal(_previousTotal); // Restore state
    }

    @Override
    public void redo() {
        execute();
    }
}