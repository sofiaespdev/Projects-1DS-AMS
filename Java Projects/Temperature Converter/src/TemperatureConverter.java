import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TemperatureConverter extends JFrame {
    JLabel title, degreesCelsius, degreesFahrenheit, degreesKelvin;
    JTextField textCelsius, textFahrenheit, textKelvin;
    JButton btnConvert;

    public TemperatureConverter() {
        super("Temperature Converter");
        Container screen = getContentPane();
        screen.setBackground(new Color(214, 217, 223));
        setLayout(null);

        title = new JLabel("Temperature Converter", SwingConstants.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 12));
        title.setForeground(new Color(0, 0, 200));
        title.setBounds(0, 30, 350, 25);
        screen.add(title);

        degreesCelsius = new JLabel("Celsius degrees");
        degreesCelsius.setFont(new Font("Verdana", Font.BOLD, 11));
        degreesCelsius.setBounds(35, 85, 120, 22);
        screen.add(degreesCelsius);

        textCelsius = new JTextField();
        textCelsius.setBounds(190, 83, 100, 22);
        screen.add(textCelsius);

        degreesFahrenheit = new JLabel("Fahrenheit degrees");
        degreesFahrenheit.setFont(new Font("Verdana", Font.BOLD, 11));
        degreesFahrenheit.setBounds(35, 120, 140, 22);
        screen.add(degreesFahrenheit);

        textFahrenheit = new JTextField();
        textFahrenheit.setEditable(false);
        textFahrenheit.setBounds(190, 118, 100, 22);
        screen.add(textFahrenheit);

        degreesKelvin = new JLabel("Kelvin degrees");
        degreesKelvin.setFont(new Font("Verdana", Font.BOLD, 11));
        degreesKelvin.setBounds(35, 155, 120, 22);
        screen.add(degreesKelvin);

        textKelvin = new JTextField();
        textKelvin.setEditable(false);
        textKelvin.setBounds(190, 153, 100, 22);
        screen.add(textKelvin);

        btnConvert = new JButton("Convert");
        btnConvert.setBounds(125, 205, 100, 25);
        screen.add(btnConvert);

        btnConvert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double celsius;

                try {
                    celsius = Double.parseDouble(textCelsius.getText().trim().replace(",", "."));
                } catch (NumberFormatException ex) {
                    textFahrenheit.setText("Invalid number");
                    textKelvin.setText("Invalid number");
                    return;
                }

                if (celsius < -273.15) {
                    textFahrenheit.setText("Below absolute zero");
                    textKelvin.setText("Below absolute zero");
                    return;
                }

                double fahrenheit = (celsius * 9 / 5) + 32;
                double kelvin = celsius + 273.15;

                textFahrenheit.setText(format(fahrenheit));
                textKelvin.setText(format(kelvin));
            }
        });

        setSize(350, 290);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private String format(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((long) valor);
        }
        return String.format(java.util.Locale.US, "%.2f", valor);
    }

    public static void main(String[] args) {
        TemperatureConverter app = new TemperatureConverter();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}