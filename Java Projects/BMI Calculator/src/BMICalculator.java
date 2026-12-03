import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BMICalculator extends JFrame {
    JLabel title, labelWeight, labelHeight, labelResult;
    JTextField textWeight, textHeight;
    JButton btnCalculate;

    public BMICalculator() {
        super("BMI Calculator");
        Container screen = getContentPane();
        setLayout(null);

        title = new JLabel("BMI Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(0, 10, 300, 25);
        screen.add(title);

        labelWeight = new JLabel("Weight (kg):");
        labelWeight.setFont(new Font("Arial", Font.BOLD, 12));
        labelWeight.setBounds(20, 55, 90, 22);
        screen.add(labelWeight);

        textWeight = new JTextField();
        textWeight.setBounds(120, 55, 160, 22);
        screen.add(textWeight);

        labelHeight = new JLabel("Height (m):");
        labelHeight.setFont(new Font("Arial", Font.BOLD, 12));
        labelHeight.setBounds(20, 90, 90, 22);
        screen.add(labelHeight);

        textHeight = new JTextField();
        textHeight.setBounds(120, 90, 160, 22);
        screen.add(textHeight);

        btnCalculate = new JButton("Calculate BMI");
        btnCalculate.setBounds(20, 130, 260, 25);
        screen.add(btnCalculate);

        labelResult = new JLabel("", SwingConstants.CENTER);
        labelResult.setFont(new Font("Arial", Font.BOLD, 12));
        labelResult.setBounds(0, 170, 300, 40);
        screen.add(labelResult);

        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double weight, height;

                try {
                    weight = Double.parseDouble(textWeight.getText().trim().replace(",", "."));
                    height = Double.parseDouble(textHeight.getText().trim().replace(",", "."));
                } catch (NumberFormatException ex) {
                    showError("Type only numbers");
                    return;
                }

                if (weight <= 0 || height <= 0) {
                    showError("Weight and height must be positive");
                    return;
                }

                if (height > 3) {
                    showError("Type height in meters (ex.: 1,75)");
                    return;
                }

                double bmi = weight / (height * height);

                String situation;
                if (bmi < 18) {
                    situation = "Underweight";
                } else if (bmi > 18.5 & bmi < 25) {
                    situation = "Ideal weight";
                } else {
                    situation = "Above the ideal weight";
                }

                labelResult.setForeground(Color.BLACK);
                labelResult.setText("<html><center>IMC: " + String.format("%.2f", bmi)
                        + "<br>" + situation + "</center></html>");
            }
        });

        setSize(310, 255);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void showError(String mensagem) {
        labelResult.setForeground(Color.RED);
        labelResult.setText(mensagem);
    }

    public static void main(String[] args) {
        BMICalculator app = new BMICalculator();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}