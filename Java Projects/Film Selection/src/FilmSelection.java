import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class FilmSelection extends JFrame {
    JLabel title;
    JCheckBox action, comedy, romcom, fiction, romance, suspense, horror;
    JButton ok, cancel;

    public FilmSelection() {
        super("Film Selection");
        Container screen = getContentPane();
        setLayout(null);

        title = new JLabel("Film Selection");
        title.setFont(new Font("Verdana", Font.BOLD | Font.ITALIC, 24));
        title.setBounds(60,20,300,50);
        screen.add(title);

        action = new JCheckBox("Action");
        action.setBounds(20, 80, 200, 25);
        screen.add(action);

        comedy = new JCheckBox("Comedy");
        comedy.setBounds(20, 110, 200, 25);
        screen.add(comedy);

        romcom = new JCheckBox("Romantic Comedy");
        romcom.setBounds(20, 140, 200, 25);
        screen.add(romcom);

        fiction = new JCheckBox("Fiction");
        fiction.setBounds(20, 170, 200, 25);
        screen.add(fiction);

        romance = new JCheckBox("Romance");
        romance.setBounds(20, 200, 200, 25);
        screen.add(romance);

        suspense = new JCheckBox("Suspense");
        suspense.setBounds(20, 230, 200, 25);
        screen.add(suspense);

        horror = new JCheckBox("Horror");
        horror.setBounds(20, 260, 200, 25);
        screen.add(horror);

        ok = new JButton("Ok");
        ok.setBounds(65, 305, 100, 30);
        screen.add(ok);

        cancel = new JButton("Cancel");
        cancel.setBounds(185, 305, 100, 30);
        screen.add(cancel);

        ok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                boolean selection = false;

                if (action.isSelected()) { mostrarImagem("Action", "John_Wick_3_Parabellum.png"); selection = true; }
                if (comedy.isSelected()) { mostrarImagem("Comedy", "Os_Farofeiros.png"); selection = true; }
                if (romcom.isSelected()) { mostrarImagem("Romantic Comedy", "10_Things_I_Hate_About_You.png"); selection = true; }
                if (fiction.isSelected()) { mostrarImagem("Fiction", "Dune_2021.png"); selection = true; }
                if (romance.isSelected()) { mostrarImagem("Romance", "The_Notebook_poster.png"); selection = true; }
                if (suspense.isSelected()) { mostrarImagem("Suspense", "Parasita.png"); selection = true; }
                if (horror.isSelected()) { mostrarImagem("Horror", "Invocacao_do_mal.png"); selection = true; }

                if (!selection) {
                    JOptionPane.showMessageDialog(null, "Select a genre.", "Warn!", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setSize(380,400);
        setVisible(true);
        setLocationRelativeTo(null);

    }
    private void mostrarImagem(String genre, String nomeArquivo) {
        File file = new File("images", nomeArquivo);

        if (!file.exists()) {
            JOptionPane.showMessageDialog(this,
                    "Image not found: " + file.getAbsolutePath(),  "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ImageIcon image = new ImageIcon(file.getPath());
        Image img = image.getImage().getScaledInstance(300, -1, Image.SCALE_SMOOTH);

        JPanel panel = new JPanel(new BorderLayout(0, 10));

        JLabel textTitle = new JLabel(genre, SwingConstants.CENTER);
        textTitle.setFont(new Font("Verdana", Font.BOLD | Font.ITALIC, 20));

        panel.add(textTitle, BorderLayout.NORTH);
        panel.add(new JLabel(new ImageIcon(img)), BorderLayout.CENTER);

        JOptionPane.showMessageDialog(this, panel, genre, JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        FilmSelection app = new FilmSelection();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}