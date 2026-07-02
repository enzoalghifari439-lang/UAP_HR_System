package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PegawaiView extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public PegawaiView() {
        setTitle("Data Pegawai");
        setSize(500, 300);
        
        model = new DefaultTableModel(new String[]{"ID", "Nama", "Jabatan"}, 0);
        table = new JTable(model);
        
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        // Nanti kita panggil fungsi loadData() di sini
        loadData();
    }

    private void loadData() {
        // Tambahkan data dummy dulu untuk tes, nanti kita ganti dengan data dari DB
        model.addRow(new Object[]{"1", "Bambang", "Manager"});
    }
}