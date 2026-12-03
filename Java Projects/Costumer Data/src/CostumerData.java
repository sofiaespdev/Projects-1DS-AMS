import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.text.*;

public class CostumerData extends JFrame{
    JLabel CEP, Telefone, CPF, Date;
    JFormattedTextField textCEP, textTelefone, textCPF, textDate;

    public CostumerData(){
        super("Costumer Data");
        Container screen = getContentPane();
        setLayout(null);

        CEP = new JLabel("CEP:");
        CEP.setBounds(45,35,80,20);
        screen.add(CEP);

        Telefone = new JLabel("Telefone:");
        Telefone.setBounds(45,71,80,20);
        screen.add(Telefone);

        CPF = new JLabel("CPF:");
        CPF.setBounds(45,107,80,20);
        screen.add(CPF);

        Date = new JLabel("Data:");
        Date.setBounds(45,143,80,20);
        screen.add(Date);

        try {
            MaskFormatter mascaraCEP = new MaskFormatter("#####-###");
            MaskFormatter mascaraTelefone = new MaskFormatter("(##)#####-####");
            MaskFormatter mascaraCPF = new MaskFormatter("###.###.###-##");
            MaskFormatter mascaraData = new MaskFormatter("##/##/####");

            mascaraCEP.setPlaceholderCharacter('_');
            mascaraTelefone.setPlaceholderCharacter('_');
            mascaraCPF.setPlaceholderCharacter('_');
            mascaraData.setPlaceholderCharacter('_');

            textCEP = new JFormattedTextField(mascaraCEP);
            textTelefone = new JFormattedTextField(mascaraTelefone);
            textCPF = new JFormattedTextField(mascaraCPF);
            textDate = new JFormattedTextField(mascaraData);

        } catch (ParseException e) {
            e.printStackTrace();
        }

        textCEP.setBounds(135,35,80,20);
        screen.add(textCEP);

        textTelefone.setBounds(135,71,95,20);
        screen.add(textTelefone);

        textCPF.setBounds(135,107,95,20);
        screen.add(textCPF);

        textDate.setBounds(135,143,80,20);
        screen.add(textDate);

        setSize(350,250);
        setVisible(true);
        setLocationRelativeTo(null);

    }

    public static void main(String[] args) {
        CostumerData app = new CostumerData();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}