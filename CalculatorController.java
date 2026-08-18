package Calculator;

import javax.swing.JButton;

public class CalculatorController {

    CalculatorModel model;
    CalculatorView view;

    boolean calculated = false;
    boolean errorState = false;

    public CalculatorController(
            CalculatorModel m,
            CalculatorView v) {

        model = m;
        view = v;

        // Number buttons
        for (JButton b : view.nums)
            b.addActionListener(e -> add(b.getText()));

        // Operators
        view.add.addActionListener(e -> add("+"));
        view.sub.addActionListener(e -> add("-"));
        view.mul.addActionListener(e -> add("*"));
        view.div.addActionListener(e -> add("/"));

        // Parentheses
        view.open.addActionListener(e -> add("("));
        view.close.addActionListener(e -> add(")"));

        // Decimal
        view.dot.addActionListener(e -> add("."));

        // Double zero
        view.zeroZero.addActionListener(e -> add("00"));

        // Equal
        view.equal.addActionListener(e -> calculate());

        // Clear
        view.clear.addActionListener(e -> clear());
    }

    private void add(String value) {

        // If previous result was an ERROR,
        // start completely new calculation.
        if (errorState) {
            view.display.setText("");
            errorState = false;
            calculated = false;
        }

        // If previous operation was "="
        // and user enters a number, decimal or "(",
        // start a new calculation.
        else if (calculated &&
                (Character.isDigit(value.charAt(0))
                 || value.equals(".")
                 || value.equals("("))) {

            view.display.setText("");
            calculated = false;
        }

        // If calculated = true and an operator is entered,
        // continue using the previous result.
        view.display.setText(
                view.display.getText() + value
        );

        calculated = false;
    }

    private void calculate() {

        String expression =
                view.display.getText();

        if (expression.isEmpty())
            return;

        try {

        	double result =
        	        model.calculate(expression);

        	boolean division =
        	        expression.contains("/");

        	view.display.setText(
        	        model.format(result, division)
        	);

            calculated = true;
            errorState = false;

        } catch (ArithmeticException e) {

            view.display.setText(
                    "Divide by zero"
            );

            calculated = false;
            errorState = true;

        } catch (Exception e) {

            view.display.setText(
                    "Invalid"
            );

            calculated = false;
            errorState = true;
        }
    }

    private void clear() {

        view.display.setText("");

        calculated = false;
        errorState = false;
    }
}