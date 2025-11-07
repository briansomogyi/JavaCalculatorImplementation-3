package org.example;

// The Receiver
public class Calculator {
    private int _total = 0;

    public int getTotal() {
        return _total;
    }

    public void setTotal(int total) {
        System.out.println("--- Restoring total to: " + total + " ---");
        _total = total;
    }

    public void Calculate(Operations operation, int operand) {
        switch (operation) {
            case Add -> {
                int newTotal = _total + operand;
                System.out.println(_total + " + " + operand + " = " + newTotal);
                _total = newTotal;
            }
            case Subtract -> {
                int newTotal = _total - operand;
                System.out.println(_total + " - " + operand + " = " + newTotal);
                _total = newTotal;
            }
            case Multiply -> {
                int newTotal = _total * operand;
                System.out.println(_total + " * " + operand + " = " + newTotal);
                _total = newTotal;
            }
            case Divide -> {
                if (operand != 0) {
                    int newTotal = _total / operand;
                    System.out.println(_total + " / " + operand + " = " + newTotal);
                    _total = newTotal;
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                }
            }
        }
    }
}