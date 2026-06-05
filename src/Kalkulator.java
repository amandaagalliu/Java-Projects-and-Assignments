import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Kalkulator {


        public static void main(String[] args) {
            JFrame frame = new JFrame("Kalkulator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 250);
            frame.setLocation(100, 100);

            JTextField numri1 = new JTextField(5);
            JTextField numri2 = new JTextField(5);
            JTextField rezultati = new JTextField();
            rezultati.setEditable(false);
            rezultati.setBackground(Color.LIGHT_GRAY);

            // Butonat me simbole
            JButton plus = new JButton("+");
            JButton minus = new JButton("-");
            JButton multiply = new JButton("*");
            JButton divide = new JButton("/");
            JButton pastro = new JButton("Pastro");

            // Paneli i inputeve në një rresht
            JPanel inputPanel = new JPanel();
            inputPanel.add(numri1);
            inputPanel.add(plus);
            inputPanel.add(minus);
            inputPanel.add(multiply);
            inputPanel.add(divide);
            inputPanel.add(numri2);

            // Paneli kryesor
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.add(inputPanel, BorderLayout.NORTH);
            mainPanel.add(rezultati, BorderLayout.CENTER);
            mainPanel.add(pastro, BorderLayout.SOUTH);

            // Event i përbashkët për butonat
            ActionListener veprim = e -> {
                try {
                    double n1 = Double.parseDouble(numri1.getText());
                    double n2 = Double.parseDouble(numri2.getText());
                    double res = 0;
                    String simbol = ((JButton) e.getSource()).getText();

                    switch (simbol) {
                        case "+" -> res = n1 + n2;
                        case "-" -> res = n1 - n2;
                        case "*" -> res = n1 * n2;
                        case "/" -> {
                            if (n2 == 0) {
                                rezultati.setText(rezultati.getText() + "\nNuk pjestohen me zero!");
                                return;
                            }
                            res = n1 / n2;
                        }
                    }

                    String histori = numri1.getText() + " " + simbol + " " + numri2.getText() + " = " + res;
                    rezultati.setText(rezultati.getText() + histori + "\n");

                } catch (NumberFormatException ex) {
                    rezultati.setText(rezultati.getText() + "Gabim: Jep numra të vlefshëm!\n");
                }
            };

            // Lidh butonat
            plus.addActionListener(veprim);
            minus.addActionListener(veprim);
            multiply.addActionListener(veprim);
            divide.addActionListener(veprim);

            // Butoni pastro
            pastro.addActionListener(e -> {
                numri1.setText("");
                numri2.setText("");
                rezultati.setText("");
            });

            // Vendos në frame
            frame.add(mainPanel);
            frame.setVisible(true);
        }
    }
