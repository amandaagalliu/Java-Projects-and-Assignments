import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class StudentAppGUI extends JFrame {


        private DefaultListModel<String> listModel;
        private JList<String> studentList;
        private java.util.List<Student> students;

        public StudentAppGUI() {
            students = new ArrayList<>();
            listModel = new DefaultListModel<>();
            studentList = new JList<>(listModel);

            JButton addButton = new JButton("Shtoni një student të ri");
            JButton searchButton = new JButton("Kërkoni një student");
            JButton sortButton = new JButton("Renditni studentët");

            addButton.addActionListener(e -> addStudent());
            searchButton.addActionListener(e -> searchStudent());
            sortButton.addActionListener(e -> sortStudents());

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(addButton);
            buttonPanel.add(searchButton);
            buttonPanel.add(sortButton);

            setLayout(new BorderLayout());
            add(buttonPanel, BorderLayout.NORTH);
            add(new JScrollPane(studentList), BorderLayout.CENTER);

            setTitle("Klasa Student");
            setSize(400, 300);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setVisible(true);
        }

        private void addStudent() {
            String name = JOptionPane.showInputDialog(this, "Jepni një emer studenti:");
            if (name != null && !name.trim().isEmpty()) {
                Student s = new Student(name.trim());
                students.add(s);
                listModel.addElement(s.getName());
            }
        }

        private void searchStudent() {
            String name = JOptionPane.showInputDialog(this, "Kërkoni një emer studenti:");
            if (name != null && !name.trim().isEmpty()) {
                boolean found = false;
                for (Student s : students) {
                    if (s.getName().equalsIgnoreCase(name.trim())) {
                        JOptionPane.showMessageDialog(this, "Studenti ekziston: " + s.getName());
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    JOptionPane.showMessageDialog(this, "Studenti nuk u gjet.");
                }
            }
        }

        private void sortStudents() {
            students.sort(Comparator.comparing(Student::getName));
            listModel.clear();
            for (Student s : students) {
                listModel.addElement(s.getName());
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(StudentAppGUI::new);
        }
    }

    class Student {
        private String name;

        public Student(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }