import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame{
    JRadioButton sum, sub, multi, division, remainder;
    JButton btnCalculate;
    JLabel labelN1, labelN2, labelResult;
    JTextField textN1, textN2, textResult;
    ButtonGroup group;

    public Calculator () {
        super("Calculator");
        Container screen = getContentPane();
        setLayout(null);

        labelN1 = new JLabel("N1");
        labelN1.setBounds(10,10,30,20);
        screen.add(labelN1);

        textN1 = new JTextField();
        textN1.setBounds(30,10,245,22);
        screen.add(textN1);

        labelN2 = new JLabel("N2");
        labelN2.setBounds(10,50,30,20);
        screen.add(labelN2);

        textN2 = new JTextField();
        textN2.setBounds(30,50,245,22);
        screen.add(textN2);

        btnCalculate = new JButton("Calculate");
        btnCalculate.setBounds(200, 80, 90, 28);
        screen.add(btnCalculate);

        sum = new JRadioButton("Sum(+)");
        sum.setBounds(10, 77, 120, 25);
        screen.add(sum);

        sub = new JRadioButton("Subtraction(-)");
        sub.setBounds(10, 110, 120, 25);
        screen.add(sub);

        multi = new JRadioButton("Multiplication(*)");
        multi.setBounds(10, 143, 130, 25);
        screen.add(multi);

        division = new JRadioButton("Division(/)");
        division.setBounds(10, 176, 120, 25);
        screen.add(division);

        remainder = new JRadioButton("Remainder(%)");
        remainder.setBounds(10, 209, 120, 25);
        screen.add(remainder);

        labelResult = new JLabel("Result");
        labelResult.setBounds(10, 237, 70, 20);
        screen.add(labelResult);

        textResult = new JTextField();
        textResult.setEditable(false);
        textResult.setBounds(75, 236, 245, 22);
        screen.add(textResult);

        group = new ButtonGroup();
        group.add(sum);
        group.add(sub);
        group.add(multi);
        group.add(division);
        group.add(remainder);

        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double num1, num2;

                try {
                    num1 = Double.parseDouble(textN1.getText());
                    num2 = Double.parseDouble(textN2.getText());
                } catch (NumberFormatException ex) {
                    textResult.setText("Invalid number.");
                    return;
                }

                double result;

                if (sum.isSelected()) {
                    result = num1 + num2;
                } else if (sub.isSelected()) {
                    result = num1 - num2;
                } else if (multi.isSelected()) {
                    result = num1 * num2;
                } else if (division.isSelected()) {
                    if (num2 == 0) {
                        textResult.setText("Impossible to calculate.");
                        return;
                    }
                    result = num1 / num2;
                } else if (remainder.isSelected()) {
                    if (num2 == 0) {
                        textResult.setText("Impossible to calculate.");
                        return;
                    }
                    result = num1 % num2;
                } else {
                    textResult.setText("Choose an operation.");
                    return;
                }
                textResult.setText(String.valueOf(result));
            }
        });

        setSize(340,300);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        Calculator app = new Calculator();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}