package view;

import controller.LoginController;
import model.User;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private LoginController loginController;

    public LoginView() {
        loginController = new LoginController();
        initComponents();
    }

    private void initComponents() {
        setTitle("Login Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));

        JLabel lblTitle = new JLabel("Selamat Datang!");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel lblSubtitle = new JLabel("Silakan masuk untuk melanjutkan.");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));

        headerPanel.add(lblTitle);
        headerPanel.add(lblSubtitle);

        JPanel formPanel = new JPanel(new GridLayout(4, 1, 5, 5));

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 12));

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 12));

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));

        formPanel.add(lblUsername);
        formPanel.add(txtUsername);
        formPanel.add(lblPassword);
        formPanel.add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogin.addActionListener(e -> handleLogin());
        txtPassword.addActionListener(e -> handleLogin());

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(btnLogin, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Field tidak boleh kosong!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        User user = loginController.login(username, password);

        if (user != null) {
            JOptionPane.showMessageDialog(
                this,
                "Login berhasil! Selamat datang, " + user.getUsername() + "!",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
            new MenuView(user.getUsername());
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Username atau password salah!",
                "Login Gagal",
                JOptionPane.ERROR_MESSAGE
            );
            txtPassword.setText("");
        }
    }
}