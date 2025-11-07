package org.example;

// A ConcreteCommand
public class SubtractCommand implements Command {

    private final Calculator _calculator;
    private final int _operand;

    public SubtractCommand(Calculator calculator, int operand) {
        _calculator = calculator;
        _operand = operand;
    }

    @Override
    public void execute() {
        _calculator.Calculate(Operations.Subtract, _operand);
    }

    @Override
    public void undo() {
        _calculator.Calculate(Operations.Add, _operand);
    }

    @Override
    public void redo() {
        execute();
    }
}