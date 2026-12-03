import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BookLending extends JFrame {
    JLabel title, bookname, student, name, classe, rm;
    JTextField textName, textClasse, textRM;
    JComboBox<String> books;
    JButton lend;

    public BookLending() {
        super("Book Lending");
        Container screen = getContentPane();
        setLayout(null);

        title = new JLabel("Lending");
        title.setForeground(Color.red);
        title.setFont(new Font("Verdana", Font.PLAIN, 14));
        title.setBounds(180,15,150,25);
        screen.add(title);

        bookname = new JLabel("Book:");
        bookname.setFont(new Font("Verdana", Font.BOLD, 14));
        bookname.setBounds(30,60,80,25);
        screen.add(bookname);

        String[] listBooks = {
                "Crime and Punishment - Fyodor Dostoevsky",
                "The Death of Ivan Ilyich - Leo Tolstoy",
                "Dom Casmurro - Machado de Assis",
                "The Little Prince - Antoine de Saint-Exupéry",
                "Don Quixote - Miguel de Cervantes",
                "Pride and Prejudice - Jane Austen",
                "Barren Lives - Graciliano Ramos",
                "Hamlet - William Shakespeare",
                "The Great Gatsby - F. Scott Fitzgerald",
                "1984 - George Orwell"
        };

        books = new JComboBox<>(listBooks);
        books.setBounds(180,60,240,25);
        screen.add(books);

        student = new JLabel("Student:");
        student.setFont(new Font("Verdana", Font.BOLD, 14));
        student.setBounds(30,105,80,25);
        screen.add(student);

        name = new JLabel("Name:");
        name.setFont(new Font("Verdana", Font.BOLD, 12));
        name.setBounds(30,140,60,25);
        screen.add(name);

        textName = new JTextField();
        textName.setBounds(90,140,330,25);
        screen.add(textName);

        rm = new JLabel("RM:");
        rm.setFont(new Font("Verdana", Font.BOLD, 12));
        rm.setBounds(30,175,60,25);
        screen.add(rm);

        textRM = new JTextField();
        textRM.setBounds(90,175,330,25);
        screen.add(textRM);

        classe = new JLabel("Class:");
        classe.setFont(new Font("Verdana", Font.BOLD, 12));
        classe.setBounds(30,210,60,25);
        screen.add(classe);

        textClasse = new JTextField();
        textClasse.setBounds(90,210,330,25);
        screen.add(textClasse);

        lend = new JButton("Lend");
        lend.setBounds(160,265,110,35);
        screen.add(lend);

        lend.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textName.getText().trim();
                String rm = textRM.getText().trim();
                String classe = textClasse.getText().trim();

                if (name.isEmpty() || rm.isEmpty() || classe.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Fill all fields to continue.", "Warn!",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String book = (String)books.getSelectedItem();

                String message = "Book: " + book
                        + "\nStudent: " + name
                        + "\nRM: " + rm
                        + "\nClass: " + classe;

                JOptionPane.showMessageDialog(null, message,
                        "Lend done!", JOptionPane.INFORMATION_MESSAGE);

                textName.setText("");
                textRM.setText("");
                textClasse.setText("");
                textName.requestFocus();
            }
        });

        setSize(450,360);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        BookLending app = new BookLending();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}