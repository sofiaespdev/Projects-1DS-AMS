import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuadraticEquation extends JFrame{
    JButton btncalculate;
    JLabel title, bhaskara, valueA, valueB, valueC, valueX1, valueX2;
    JTextField textValueA,textValueB, textValueC, textResultX1, textResultX2;

    public QuadraticEquation() {
        super("Solve a quadratic equation");
        Container screen = getContentPane();
        screen.setBackground(new Color(255,255,197));
        setLayout(null);

        title = new JLabel("Quadratic Equation");
        title.setFont(new Font("Arial", Font.BOLD, 14));
        title.setBounds(70,10,270,25);
        screen.add(title);

        bhaskara = new JLabel("ax\u00b2 + bx + c = 0", SwingConstants.CENTER);
        bhaskara.setFont(new Font("Arial", Font.BOLD, 12));
        bhaskara.setBounds(0,35,270,20);
        screen.add(bhaskara);

        valueA = new JLabel("Value of a");
        valueA.setBounds(20,70,80,22);
        screen.add(valueA);

        textValueA = new JTextField();
        textValueA.setBounds(110,70,140,22);
        screen.add(textValueA);

        valueB = new JLabel("Value of b");
        valueB.setBounds(20,100,80,22);
        screen.add(valueB);

        textValueB = new JTextField();
        textValueB.setBounds(110,100,140,22);
        screen.add(textValueB);

        valueC = new JLabel("Value of c");
        valueC.setBounds(20,130,80,22);
        screen.add(valueC);

        textValueC = new JTextField();
        textValueC.setBounds(110,130,140,22);
        screen.add(textValueC);

        btncalculate = new JButton("Calculate");
        btncalculate.setBounds(20,165,230,25);
        screen.add(btncalculate);

        valueX1 = new JLabel("x'");
        valueX1.setBounds(60,200,40,22);
        screen.add(valueX1);

        textResultX1 = new JTextField();
        textResultX1.setBounds(110,200,140,22);
        screen.add(textResultX1);

        valueX2 = new JLabel("x''");
        valueX2.setBounds(60,230,140,22);
        screen.add(valueX2);

        textResultX2 = new JTextField();
        textResultX2.setBounds(110,230,140,22);
        screen.add(textResultX2);

        btncalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double a, b, c;

                try {
                    a = Double.parseDouble(textValueA.getText());
                    b = Double.parseDouble(textValueB.getText());
                    c = Double.parseDouble(textValueC.getText());
                } catch (NumberFormatException ex) {
                    textResultX1.setText("Invalid number");
                    textResultX2.setText("Invalid number");
                    return;
                }

                if (a == 0) {
                    JOptionPane.showMessageDialog(null, "Impossible to calculate");
                }

                double delta = (b * b) -4 * a * c;
                if (delta < 0) {
                    textResultX1.setText("No real root");
                    textResultX2.setText("No real root");
                    return;
                }

                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);

                textResultX1.setText(String.valueOf(x1));
                textResultX2.setText(String.valueOf(x2));

            }
        });

        setSize(290,300);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        QuadraticEquation app = new QuadraticEquation();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}