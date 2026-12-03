import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AverageGrade extends JFrame {
    JLabel student, name, classe, rm, grade1, grade2, grade3, grade4, average;
    JTextField textName, textClasse, textRM, textScore1, textScore2, textScore3, textScore4, textaverage;
    JButton btnCalculate, btnOk;

    public AverageGrade() {
        super("Student's average grade");
        Container screen = getContentPane();
        setLayout(null);

        student = new JLabel("Student:");
        student.setFont(new Font("Verdana", Font.BOLD, 14));
        student.setBounds(30,20,80,25);
        screen.add(student);

        name = new JLabel("Name:");
        name.setFont(new Font("Verdana", Font.BOLD, 12));
        name.setBounds(30,55,60,25);
        screen.add(name);

        textName = new JTextField();
        textName.setBounds(90,55,330,25);
        screen.add(textName);

        rm = new JLabel("RM:");
        rm.setFont(new Font("Verdana", Font.BOLD, 12));
        rm.setBounds(30,90,60,25);
        screen.add(rm);

        textRM = new JTextField();
        textRM.setBounds(90,90,330,25);
        screen.add(textRM);

        classe = new JLabel("Class:");
        classe.setFont(new Font("Verdana", Font.BOLD, 12));
        classe.setBounds(30,125,60,25);
        screen.add(classe);

        textClasse = new JTextField();
        textClasse.setBounds(90,125,330,25);
        screen.add(textClasse);

        grade1 = new JLabel("Grade 1: ");
        grade1.setFont(new Font("Verdana", Font.BOLD, 12));
        grade1.setBounds(30,175,120,25);
        screen.add(grade1);

        textScore1 = new JTextField(2);
        textScore1.setBounds(90,175,120,25);
        screen.add(textScore1);

        grade2 = new JLabel("Grade 2: ");
        grade2.setFont(new Font("Verdana", Font.BOLD, 12));
        grade2.setBounds(240,175,120,25);
        screen.add(grade2);

        textScore2 = new JTextField();
        textScore2.setBounds(300,175,120,25);
        screen.add(textScore2);

        grade3 = new JLabel("Grade 3: ");
        grade3.setFont(new Font("Verdana", Font.BOLD, 12));
        grade3.setBounds(30,210,120,25);
        screen.add(grade3);

        textScore3 = new JTextField(2);
        textScore3.setBounds(90,210,120,25);
        screen.add(textScore3);

        grade4 = new JLabel("Grade 4: ");
        grade4.setFont(new Font("Verdana", Font.BOLD, 12));
        grade4.setBounds(240,210,120,25);
        screen.add(grade4);

        textScore4 = new JTextField(2);
        textScore4.setBounds(300,210,120,25);
        screen.add(textScore4);

        average = new JLabel("Average: ");
        average.setFont(new Font("Verdana", Font.BOLD, 12));
        average.setBounds(30,307,140,35);
        screen.add(average);

        textaverage = new JTextField();
        textaverage.setEditable(false);
        textaverage.setBounds(90,315,330,25);
        screen.add(textaverage);

        btnCalculate = new JButton("Calculate average");
        btnCalculate.setBounds(145,260,140,35);
        screen.add(btnCalculate);

        btnOk = new JButton("Ok");
        btnOk.setBounds(180,360,90,35);
        screen.add(btnOk);

        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double s1, s2, s3, s4;

                try {
                    s1 = Double.parseDouble(textScore1.getText());
                    s2 = Double.parseDouble(textScore2.getText());
                    s3 = Double.parseDouble(textScore3.getText());
                    s4 = Double.parseDouble(textScore4.getText());
                } catch (NumberFormatException ex) {
                    textaverage.setText("Invalid number");
                    return;
                }

                double resultaverage = (s1 + s2 + s3 + s4) / 4;

                textaverage.setText(String.valueOf(resultaverage));
            }
        });

        btnOk.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textName.getText().trim();
                String rm = textRM.getText().trim();
                String classe = textClasse.getText().trim();
                String averagescore = textaverage.getText().trim();

                if (name.isEmpty() || rm.isEmpty() || classe.isEmpty() || averagescore.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Fill all fields to continue.", "Warn!",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String message = "\nStudent: " + name
                        + "\nRM: " + rm
                        + "\nClass: " + classe
                        + "\nAverage: " + averagescore;


                JOptionPane.showMessageDialog(null, message,
                        "Student's average grade!", JOptionPane.INFORMATION_MESSAGE);

                textName.setText("");
                textRM.setText("");
                textClasse.setText("");
                textScore1.setText("");
                textScore2.setText("");
                textScore3.setText("");
                textScore4.setText("");
                textaverage.setText("");
                textName.requestFocus();
            }
        });

        setSize(450,460);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        AverageGrade app = new AverageGrade();

        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
