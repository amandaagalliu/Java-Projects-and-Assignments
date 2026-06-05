import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;public class TelefonGUI {


    public static class telefonGUI extends JFrame {
        private final JTextField textField;

        public telefonGUI() {
            setTitle("Telefon");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(300, 400);
            setLayout(new BorderLayout());

            textField = new JTextField();
            textField.setEditable(false);

            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new GridLayout(4, 3, 5, 5));

            String[] buttons = {
                    "1", "2", "3",
                    "4", "5", "6",
                    "7", "8", "9",
                    "*", "0", "#"
            };

            for (String label : buttons) {
                JButton button = new JButton(label);
                button.setFont(new Font("Arial", Font.BOLD, 20));
                button.addActionListener(new ButtonClickListener());
                buttonPanel.add(button);
            }

            JPanel southPanel = new JPanel(new BorderLayout());
            southPanel.add(new JLabel("Numri: "), BorderLayout.WEST);
            southPanel.add(textField, BorderLayout.CENTER);

            add(buttonPanel, BorderLayout.CENTER);
            add(southPanel, BorderLayout.SOUTH);

            setVisible(true);
        }

        private class ButtonClickListener implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                textField.setText(textField.getText() + command);
            }
        }

        public static void main(String[] args) {
            new telefonGUI();
        }
    }
}
