import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PythagoreanTheorem extends JFrame {
    JLabel title, formula, legA, legB, hypotenuse;
    JTextField textvalueA, textvalueB;
    JButton btnCalculate;

    public PythagoreanTheorem() {
        super("Pythagorean Theorem");
        Container screen = getContentPane();
        setLayout(null);

        title = new JLabel("Pythagorean Theorem", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(0, 10, 300, 25);
        screen.add(title);

        formula = new JLabel("c\u00b2 = a\u00b2 + b\u00b2", SwingConstants.CENTER);
        formula.setFont(new Font("Arial", Font.PLAIN, 13));
        formula.setBounds(0, 35, 300, 20);
        screen.add(formula);

        legA = new JLabel("Leg a:");
        legA.setFont(new Font("Arial", Font.BOLD, 12));
        legA.setBounds(20, 70, 90, 22);
        screen.add(legA);

        textvalueA = new JTextField();
        textvalueA.setBounds(120, 70, 160, 22);
        screen.add(textvalueA);

        legB = new JLabel("Leg b:");
        legB.setFont(new Font("Arial", Font.BOLD, 12));
        legB.setBounds(20, 100, 90, 22);
        screen.add(legB);

        textvalueB = new JTextField();
        textvalueB.setBounds(120, 100, 160, 22);
        screen.add(textvalueB);

        btnCalculate = new JButton("Calculate");
        btnCalculate.setBounds(20, 135, 260, 25);
        screen.add(btnCalculate);

        hypotenuse = new JLabel("", SwingConstants.CENTER);
        hypotenuse.setFont(new Font("Arial", Font.BOLD, 13));
        hypotenuse.setBounds(0, 175, 300, 25);
        screen.add(hypotenuse);

        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double a, b;

                try {
                    a = Double.parseDouble(textvalueA.getText().trim().replace(",", "."));
                    b = Double.parseDouble(textvalueB.getText().trim().replace(",", "."));
                } catch (NumberFormatException ex) {
                    mostrarErro("Type only valid numbers");
                    return;
                }

                double c = Math.sqrt(a * a + b * b);

                hypotenuse.setForeground(new Color(0, 100, 0));
                hypotenuse.setText("Hypotenuse (c) = " + c);
            }
        });

        setSize(310, 240);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void mostrarErro(String mensagem) {
        hypotenuse.setForeground(Color.RED);
        hypotenuse.setText(mensagem);
    }


    public static void main(String[] args) {
        PythagoreanTheorem app = new PythagoreanTheorem();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}