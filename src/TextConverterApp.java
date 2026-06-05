import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class TextConverterApp extends JFrame implements ActionListener {



        private final JTextArea textArea;
        private final JButton toLowerButton;
        private final JButton toUpperButton;

        public TextConverterApp() {
            setTitle("Text Converter");
            setSize(400, 300);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null); // Qendro dritaren në ekran

            // Inicializo komponentët
            textArea = new JTextArea("Shkruaj tekstin këtu...");
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setFont(new Font("Arial", Font.PLAIN, 16));

            toLowerButton = new JButton("To Lower Case");
            toUpperButton = new JButton("To Upper Case");

            // Shto veprim për butonat
            toLowerButton.addActionListener(this);
            toUpperButton.addActionListener(this);

            // Shto komponentët në frame
            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new FlowLayout());
            buttonPanel.add(toLowerButton);
            buttonPanel.add(toUpperButton);

            // Shto scroll në TextArea
            JScrollPane scrollPane = new JScrollPane(textArea);

            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);

            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String text = textArea.getText();
            if (e.getSource() == toLowerButton) {
                textArea.setText(text.toLowerCase());
            } else if (e.getSource() == toUpperButton) {
                textArea.setText(text.toUpperCase());
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(TextConverterApp::new);
        }
    }


