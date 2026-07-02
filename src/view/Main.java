package view;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Menjalankan aplikasi di thread aman Swing
        SwingUtilities.invokeLater(() -> {
            new LoginView(); // Ini memanggil tampilan Login yang sudah kita buat
        });
    }
}