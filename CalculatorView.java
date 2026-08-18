package Calculator;

import javax.swing.*;
import java.awt.*;

public class CalculatorView extends JFrame {

    private static final long serialVersionUID = 1L;

    JTextField display = new JTextField();

    JButton[] nums = new JButton[10];

    JButton add = new JButton("+");
    JButton sub = new JButton("-");
    JButton mul = new JButton("*");
    JButton div = new JButton("/");

    JButton open = new JButton("(");
    JButton close = new JButton(")");

    JButton dot = new JButton(".");
    JButton zeroZero = new JButton("00");

    JButton equal = new JButton("=");
    JButton clear = new JButton("C");

    // Changed from 400x500 / 4-column layout
    JPanel panel = new JPanel(new GridBagLayout());

    Color background = new Color(95, 95, 95);
    Color numberColor = new Color(65, 70, 75);
    Color operatorColor = new Color(235, 140, 35);
    Color clearColor = new Color(210, 55, 55);
    Color equalColor = new Color(95, 175, 65);

    public CalculatorView() {

        setTitle("Ratn - Calculator");

        // Wider window
        setSize(650, 550);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(background);

        // Display
        display.setFont(
                new Font("Arial", Font.BOLD, 32)
        );

        display.setHorizontalAlignment(
                JTextField.RIGHT
        );

        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setForeground(Color.BLACK);

        display.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 15, 10, 15
                )
        );

        // Number buttons
        for (int i = 0; i < 10; i++) {

            nums[i] =
                    new JButton(String.valueOf(i));

            styleButton(nums[i], numberColor);
        }

        // Operators
        styleButton(add, operatorColor);
        styleButton(sub, operatorColor);
        styleButton(mul, operatorColor);
        styleButton(div, operatorColor);

        // Other buttons
        styleButton(open, numberColor);
        styleButton(close, numberColor);
        styleButton(dot, numberColor);
        styleButton(zeroZero, numberColor);

        styleButton(clear, clearColor);
        styleButton(equal, equalColor);

        // Arrange buttons
        addButtons();

        // Footer
        JLabel name = new JLabel(
                "Ratn Kumar Sharma - 24EARCS128",
                SwingConstants.CENTER
        );

        name.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        name.setForeground(Color.WHITE);

        JPanel footer =
                new JPanel(new BorderLayout());

        footer.setBackground(background);
        footer.add(name, BorderLayout.CENTER);

        // Main layout
        add(display, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        panel.setBackground(background);

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 8, 8, 8
                )
        );

        setVisible(true);
    }

    private void addButtons() {

        // Row 1
        addButton(open, 0, 0);
        addButton(close, 1, 0);
        addButton(clear, 2, 0);
        addButton(div, 3, 0);

        // Row 2
        addButton(nums[7], 0, 1);
        addButton(nums[8], 1, 1);
        addButton(nums[9], 2, 1);
        addButton(mul, 3, 1);

        // Row 3
        addButton(nums[4], 0, 2);
        addButton(nums[5], 1, 2);
        addButton(nums[6], 2, 2);
        addButton(sub, 3, 2);

        // Row 4
        addButton(nums[1], 0, 3);
        addButton(nums[2], 1, 3);
        addButton(nums[3], 2, 3);
        addButton(add, 3, 3);

        // Row 5
        addButton(nums[0], 0, 4);
        addButton(zeroZero, 1, 4);
        addButton(dot, 2, 4);
        addButton(equal, 3, 4);
    }

    private void addButton(
            Component button,
            int x,
            int y) {

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = x;
        gbc.gridy = y;

        // Makes keys expand equally
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        gbc.fill =
                GridBagConstraints.BOTH;

        gbc.insets =
                new Insets(5, 5, 5, 5);

        panel.add(button, gbc);
    }

    private void styleButton(
            JButton button,
            Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(40, 40, 40)
                )
        );
    }
}