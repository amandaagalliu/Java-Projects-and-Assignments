import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class lista {


        public static void main(String[] args) {
            JFrame frame = new JFrame("Lista");
            JTextField textField = new JTextField(15);
            JButton shtoBtn = new JButton("Shto");
            JButton pastroBtn = new JButton("Pastro");

            DefaultListModel<String> modeli = new DefaultListModel<>();
            JList<String> lista = new JList<>(modeli);

            // Veprimi kur klikohet "Shto"
            shtoBtn.addActionListener(e -> {
                String tekst = textField.getText().trim();
                if (!tekst.isEmpty()) {
                    modeli.addElement(tekst);
                    textField.setText("");
                }
            });

            // Veprimi kur klikohet "Pastro"
            pastroBtn.addActionListener(e -> modeli.clear());

            frame.setLayout(new FlowLayout());
            frame.add(textField);
            frame.add(shtoBtn);
            frame.add(pastroBtn);
            frame.add(new JScrollPane(lista));

            frame.setSize(300, 250);
            frame.setLocation(100, 100);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }
    }


