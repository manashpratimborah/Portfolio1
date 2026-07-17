import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Custom Exception for Negative Numbers
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class CalculatorUI extends JFrame implements ActionListener {

    private JTextField txtNum1, txtNum2, txtResult;
    private JComboBox<String> cmbOperator;
    private JButton btnEqual;

    public CalculatorUI() {
        setTitle("Simple Calculator");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblNum1 = new JLabel("First Number:");
        JLabel lblNum2 = new JLabel("Second Number:");
        JLabel lblOperator = new JLabel("Operator:");
        JLabel lblResult = new JLabel("Result:");

        txtNum1 = new JTextField();
        txtNum2 = new JTextField();

        String operators[] = {"Select", "+", "-", "*", "/"};
        cmbOperator = new JComboBox<>(operators);

        btnEqual = new JButton("=");
        btnEqual.addActionListener(this);

        txtResult = new JTextField();
        txtResult.setEditable(false);

        add(lblNum1);
        add(txtNum1);

        add(lblNum2);
        add(txtNum2);

        add(lblOperator);
        add(cmbOperator);

        add(btnEqual);
        add(new JLabel(""));

        add(lblResult);
        add(txtResult);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    private int getPositiveInteger(String value)
            throws NumberFormatException, NegativeNumberException {

        int num = Integer.parseInt(value);

        if (num < 0) {
            throw new NegativeNumberException(
                    "Only positive integers are allowed.");
        }

        return num;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            String op = (String) cmbOperator.getSelectedItem();

            if (op.equals("Select")) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select an operator.",
                        "Operator Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int num1 = getPositiveInteger(txtNum1.getText());
            int num2 = getPositiveInteger(txtNum2.getText());

            double result = 0;

            switch (op) {
                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(
                                this,
                                "Division by zero is not allowed.",
                                "Math Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    result = (double) num1 / num2;
                    break;
            }

            txtResult.setText(String.valueOf(result));

        }
        catch (NegativeNumberException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Negative Number Error",
                    JOptionPane.ERROR_MESSAGE);
        }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorUI());
    }
}
