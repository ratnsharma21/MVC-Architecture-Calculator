package Calculator;

public class CalculatorModel {

    private int pos;

    public double calculate(String s) {

        s = s.replace(" ", "");

        if (s.isEmpty())
            throw new IllegalArgumentException();

        pos = 0;

        double result = expression(s);

        if (pos != s.length())
            throw new IllegalArgumentException();

        return result;
    }

    // Handles + and -
    private double expression(String s) {

        double result = term(s);

        while (pos < s.length()) {

            char op = s.charAt(pos);

            if (op != '+' && op != '-')
                break;

            pos++;

            double next = term(s);

            if (op == '+')
                result += next;
            else
                result -= next;
        }

        return result;
    }

    // Handles *, / and implicit multiplication
    private double term(String s) {

        double result = factor(s);

        while (pos < s.length()) {

            char op = s.charAt(pos);

            if (op == '*' || op == '/') {

                pos++;

                double next = factor(s);

                if (op == '/' && next == 0)
                    throw new ArithmeticException();

                if (op == '*')
                    result *= next;
                else
                    result /= next;

            } else if (op == '(') {

                // Example: 2(3+4)
                result *= factor(s);

            } else {
                break;
            }
        }

        return result;
    }

    // Handles numbers, decimals and parentheses
    private double factor(String s) {

        if (pos >= s.length())
            throw new IllegalArgumentException();

        // Parentheses
        if (s.charAt(pos) == '(') {

            pos++;

            double result = expression(s);

            if (pos >= s.length() ||
                s.charAt(pos) != ')')
                throw new IllegalArgumentException();

            pos++;

            return result;
        }

        // Number
        int start = pos;

        while (pos < s.length() &&
              (Character.isDigit(s.charAt(pos)) ||
               s.charAt(pos) == '.')) {

            pos++;
        }

        if (start == pos)
            throw new IllegalArgumentException();

        return Double.parseDouble(
                s.substring(start, pos)
        );
    }

    // Format result according to operation
    public String format(double n, boolean division) {

        if (division)
            return String.format("%.5f", n);

        return String.format("%.2f", n);
    }
}