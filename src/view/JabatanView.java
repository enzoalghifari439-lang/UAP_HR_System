package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import repository.JabatanRepository;
import entity.Jabatan;

public class JabatanView extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public JabatanView() {
        setTitle("Kelola Jabatan");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Data Jabatan", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        String[] columnNames = {"ID", "Nama Jabatan", "Level"};
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setFillsViewportHeight(true);

        JButton backButton = new JButton("Kembali ke Tampilan Awal");
        backButton.addActionListener(e -> {
            this.dispose();
            new DashboardView().setVisible(true);
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);
        loadData();
    }

    private void loadData() {
        try {
            JabatanRepository repo = new JabatanRepository();
            List<Jabatan> list = repo.getAll();
            model.setRowCount(0);
            for (Jabatan j : list) {
                model.addRow(new Object[]{j.getIdJabatan(), j.getNamaJabatan(), j.getLevelJabatan()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
