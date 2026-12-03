import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TriangleType extends JFrame {
    JLabel side1, side2, side3, resultType;
    JTextField text1, text2, text3;
    JButton btnVerify;

    public TriangleType() {
        super("Triangle Type");
        Container screen = getContentPane();
        setLayout(null);

        side1 = new JLabel("Side 1:");
        side1.setFont(new Font("Arial", Font.PLAIN, 12));
        side1.setBounds(25, 25, 50, 22);
        screen.add(side1);

        text1 = new JTextField();
        text1.setBounds(80, 25, 100, 22);
        screen.add(text1);

        side2 = new JLabel("Side 2:");
        side2.setFont(new Font("Arial", Font.PLAIN, 12));
        side2.setBounds(25, 60, 50, 22);
        screen.add(side2);

        text2 = new JTextField();
        text2.setBounds(80, 60, 100, 22);
        screen.add(text2);

        side3 = new JLabel("Side 3:");
        side3.setFont(new Font("Arial", Font.PLAIN, 12));
        side3.setBounds(25, 95, 50, 22);
        screen.add(side3);

        text3 = new JTextField();
        text3.setBounds(80, 95, 100, 22);
        screen.add(text3);

        btnVerify = new JButton("Verify Type");
        btnVerify.setBounds(25, 135, 155, 25);
        screen.add(btnVerify);

        resultType = new JLabel("", SwingConstants.CENTER);
        resultType.setFont(new Font("Arial", Font.PLAIN, 12));
        resultType.setBounds(195, 60, 175, 22);
        screen.add(resultType);

        btnVerify.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double a, b, c;

                try {
                    a = Double.parseDouble(text1.getText().trim().replace(",", "."));
                    b = Double.parseDouble(text2.getText().trim().replace(",", "."));
                    c = Double.parseDouble(text3.getText().trim().replace(",", "."));
                } catch (NumberFormatException ex) {
                    showError("Type only numbers");
                    return;
                }

                if (a <= 0 || b <= 0 || c <= 0) {
                    showError("The sides must be positive numbers");
                    return;
                }

                if (a >= b + c || b >= a + c || c >= a + b) {
                    showError("Doesn't form a triangle");
                    return;
                }

                String tipo;
                if (a == b && b == c) {
                    tipo = "Equilateral Triangle";
                } else if (a == b || a == c || b == c) {
                    tipo = "Isosceles Triangle";
                } else {
                    tipo = "Scalene Triangle";
                }

                resultType.setForeground(Color.BLACK);
                resultType.setText(tipo);
            }
        });

        setSize(390, 210);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void showError(String mensagem) {
        resultType.setForeground(Color.RED);
        resultType.setText(mensagem);
    }

    public static void main(String[] args) {
        TriangleType app = new TriangleType();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}