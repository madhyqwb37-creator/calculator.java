import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {

    private final JTextField display = new JTextField("0");
    private double firstOperand = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public Calculator() {
        super("Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("SansSerif", Font.BOLD, 32));
        display.setPreferredSize(new Dimension(300, 70));
        add(display, BorderLayout.NORTH);

        String[] labels = {
            "C", "<-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font("SansSerif", Font.BOLD, 20));
            button.addActionListener(this);
            panel.add(button);
        }
        add(panel, BorderLayout.CENTER);

        setSize(320, 450);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (display.getText().equals("Error") && !cmd.equals("C")) {
            return;
        }

        switch (cmd) {
            case "C":
                display.setText("0");
                firstOperand = 0;
                operator = "";
                startNewNumber = true;
                break;

            case "<-":
                String text = display.getText();
                if (!startNewNumber && text.length() > 1) {
                    display.setText(text.substring(0, text.length() - 1));
                } else {
                    display.setText("0");
                    startNewNumber = true;
                }
                break;

            case "+/-":
                double neg = Double.parseDouble(display.getText()) * -1;
                display.setText(format(neg));
                break;

            case "%":
                double pct = Double.parseDouble(display.getText()) / 100;
                display.setText(format(pct));
                startNewNumber = true;
                break;

            case ".":
                if (startNewNumber) {
                    display.setText("0.");
                    startNewNumber = false;
                } else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
                break;

            case "+": case "-": case "×": case "÷":
                if (!operator.isEmpty() && !startNewNumber) {
                    calculate();
                }
                if (!display.getText().equals("Error")) {
                    firstOperand = Double.parseDouble(display.getText());
                    operator = cmd;
                    startNewNumber = true;
                }
                break;

            case "=":
                if (!operator.isEmpty()) {
                    calculate();
                    operator = "";
                }
                break;

            default: // digits
                if (startNewNumber || display.getText().equals("0")) {
                    display.setText(cmd);
                } else {
                    display.setText(display.getText() + cmd);
                }
                startNewNumber = false;
        }
    }

    private void calculate() {
        double second = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+": result = firstOperand + second; break;
            case "-": result = firstOperand - second; break;
            case "×": result = firstOperand * second; break;
            case "÷":
                if (second == 0) {
                    display.setText("Error");
                    operator = "";
                    startNewNumber = true;
                    return;
                }
                result = firstOperand / second;
                break;
        }

        display.setText(format(result));
        firstOperand = result;
        startNewNumber = true;
    }

    private String format(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().setVisible(true));
    }
}
    

