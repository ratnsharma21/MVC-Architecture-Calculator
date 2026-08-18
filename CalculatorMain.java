package Calculator;
import javax.swing.SwingUtilities;

public class CalculatorMain {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CalculatorModel model =
                    new CalculatorModel();

            CalculatorView view =
                    new CalculatorView();

            new CalculatorController(
                    model,
                    view
            );
        });
    }
}