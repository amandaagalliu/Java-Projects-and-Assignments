import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PunonjesGUI {





        public static void main(String[] args) {
            // Krijimi i frame-it
            JFrame frame = new JFrame("JTable");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);

            // Të dhënat dhe kolonat për JTable
            String[] kolonat = {"ID ", "Emri", "Mbiemri","Paga","Departamen"};
            Object[][] teDhenat = {
                    {"1", "Emer1", "Mbiemerr1","Paga","Departamen"},
                    {"2", "Emer2", "Mbiemerr2","Paga","Departamen"},
                    {"3", "Emer3", "Mbiemerr3","Paga","Departamen"},
            };

            // Modeli dhe tabela
            DefaultTableModel model = new DefaultTableModel(teDhenat, kolonat);
            JTable tabela = new JTable(model);

            // Shto mouse listener për të kapur klikimet në qeliza
            tabela.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    int rreshti = tabela.getSelectedRow();
                    int kolona = tabela.getSelectedColumn();
                    Object vlera = tabela.getValueAt(rreshti, kolona);
                    JOptionPane.showMessageDialog(frame, "Vlera e zgjedhur: " + vlera);
                }
            });

            // Vendos tabela në JScrollPane dhe më pas në frame
            JScrollPane scrollPane = new JScrollPane(tabela);
            frame.add(scrollPane);
            frame.setVisible(true);
        }
    }



