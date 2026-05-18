package view;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {

    private String loggedInUser;

    public MenuView(String username) {
        this.loggedInUser = username;
        initComponents();
    }

    private void initComponents() {
        setTitle("Menu Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        mainPanel.setBackground(Color.WHITE);

        // ── Header: tampilkan nama user yang login ──
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Selamat Datang! " + loggedInUser);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel lblSub = new JLabel("Silakan pilih untuk melanjutkan.");
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSub.setForeground(Color.GRAY);

        headerPanel.add(lblTitle);
        headerPanel.add(lblSub);

        // ── Tombol ──
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        btnPanel.setBackground(Color.WHITE);

        JButton btnMahasiswa = createMenuButton("Mahasiswa", new Color(70, 130, 180));
        JButton btnDosen     = createMenuButton("Dosen",     new Color(60, 160, 100));
        JButton btnLogout    = createMenuButton("Logout",    new Color(200, 60, 60));

        btnMahasiswa.addActionListener(e -> {
            dispose();
            new MahasiswaView(loggedInUser);
        });

        btnDosen.addActionListener(e -> {
            dispose();
            new DosenView(loggedInUser);
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this, "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginView();
            }
        });

        btnPanel.add(btnMahasiswa);
        btnPanel.add(btnDosen);
        btnPanel.add(btnLogout);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createMenuButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 40));
        return btn;
    }
}
