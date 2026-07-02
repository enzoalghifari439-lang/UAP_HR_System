package view;

import service.AuthService;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame {
    private JTextField txtUsername = new JTextField(15);
    private JPasswordField txtPassword = new JPasswordField(15);
    private JButton btnLogin = new JButton("Login");
    private AuthService authService = new AuthService();

    public LoginView() {
        setTitle("Login System");
        setLayout(new java.awt.FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        add(txtUsername);
        add(new JLabel("Password:"));
        add(txtPassword);
        add(btnLogin);

        btnLogin.addActionListener(this::handleLogin);
        pack();
        setVisible(true);
    }

   private void handleLogin(ActionEvent e) {
    try {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (authService.login(username, password)) {
            JOptionPane.showMessageDialog(this, "Login Berhasil!");
        
            
            // 1. BUAT INSTANCE TAMPILAN UTAMA
            DashboardView dashboard = new DashboardView(); 
            // 2. TAMPILKAN
            dashboard.setVisible(true);
            // 3. TUTUP JENDELA LOGIN
            this.dispose(); 
            
        } else {
            JOptionPane.showMessageDialog(this, "Login Gagal!");
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
}

}