package view;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {
    public DashboardView() {
        setTitle("Dashboard Utama HR System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JLabel lblTitle = new JLabel("Selamat Datang di Sistem HR", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblTitle, BorderLayout.NORTH);

        // Panel Tombol Navigasi
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(new FlowLayout());

        JButton btnPegawai = new JButton("Kelola Pegawai");
        JButton btnDivisi = new JButton("Kelola Divisi");
        JButton btnJabatan = new JButton("Kelola Jabatan");
        JButton btnLogout = new JButton("Logout");

        panelMenu.add(btnPegawai);
        panelMenu.add(btnDivisi);
        panelMenu.add(btnJabatan);
        panelMenu.add(btnLogout);

        add(panelMenu, BorderLayout.CENTER);

        // Action Listener untuk Logout (Kembali ke Login)
        btnLogout.addActionListener(e -> {
            new LoginView(); // Kembali ke halaman login
            this.dispose();  // Tutup dashboard
        });
        btnPegawai.addActionListener(e -> {
    PegawaiView pegawaiView = new PegawaiView();
    pegawaiView.setVisible(true);
});
        btnDivisi.addActionListener(e -> {
            DivisiView divisiView = new DivisiView();
            divisiView.setVisible(true);
        });
        btnJabatan.addActionListener(e -> {
            JabatanView jabatanView = new JabatanView();
            jabatanView.setVisible(true);
        });

        // Catatan: Kamu bisa menambahkan Action Listener untuk btnPegawai, dll 
        // untuk membuka jendela baru (seperti PegawaiView) nantinya.
    }
}