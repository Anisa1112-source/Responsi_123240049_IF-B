package view;

import controller.MahasiswaController;
import model.Mahasiswa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MahasiswaView extends JFrame {

    private String loggedInUser;
    private MahasiswaController controller;

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;

    public MahasiswaView(String username) {
        this.loggedInUser = username;
        this.controller   = new MahasiswaController();
        initComponents();
        loadData(controller.getAllMahasiswa());
    }

    private void initComponents() {
        setTitle("Daftar Mahasiswa");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // ── Search bar ──
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Arial", Font.PLAIN, 13));
        JButton btnCari = new JButton("Cari");
        btnCari.setFont(new Font("Arial", Font.BOLD, 12));
        btnCari.setBackground(new Color(70, 130, 180));
        btnCari.setForeground(Color.WHITE);
        btnCari.setFocusPainted(false);

        btnCari.addActionListener(e -> handleSearch());
        txtSearch.addActionListener(e -> handleSearch());

        searchPanel.add(txtSearch, BorderLayout.CENTER);
        searchPanel.add(btnCari, BorderLayout.EAST);

        // ── Tabel ──
        String[] columns = {"ID", "Nama", "NIM", "Angkatan"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(22);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Sembunyikan kolom ID tapi tetap ada datanya
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scrollPane = new JScrollPane(table);

        // ── Tombol CRUD ──
        JPanel btnPanel = new JPanel(new GridLayout(4, 1, 0, 6));
        JButton btnTambah = createBtn("Tambah Mahasiswa", new Color(60, 160, 100));
        JButton btnEdit   = createBtn("Edit Mahasiswa",   new Color(255, 165, 0));
        JButton btnHapus  = createBtn("Hapus Mahasiswa",  new Color(200, 60, 60));
        JButton btnKembali= createBtn("Kembali",          new Color(100, 100, 100));

        btnTambah.addActionListener(e -> handleTambah());
        btnEdit.addActionListener(e -> handleEdit());
        btnHapus.addActionListener(e -> handleHapus());
        btnKembali.addActionListener(e -> {
            dispose();
            new MenuView(loggedInUser);
        });

        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnKembali);

        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane,  BorderLayout.CENTER);
        mainPanel.add(btnPanel,    BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // ─── Load data ke tabel ───────────────────────────────────────────────────
    private void loadData(List<Mahasiswa> list) {
        tableModel.setRowCount(0);
        for (Mahasiswa m : list) {
            tableModel.addRow(new Object[]{
                m.getId(), m.getNama(), m.getNim(), m.getAngkatan()
            });
        }
    }

    // ─── Search ──────────────────────────────────────────────────────────────
    private void handleSearch() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadData(controller.getAllMahasiswa());
        } else {
            loadData(controller.searchMahasiswa(keyword));
        }
    }

    // ─── Tambah ──────────────────────────────────────────────────────────────
    private void handleTambah() {
        JTextField fNama     = new JTextField();
        JTextField fNim      = new JTextField();
        JTextField fAngkatan = new JTextField();

        Object[] fields = {
            "Nama:",     fNama,
            "NIM:",      fNim,
            "Angkatan:", fAngkatan
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Tambah Mahasiswa", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            String nama     = fNama.getText().trim();
            String nim      = fNim.getText().trim();
            String angkatan = fAngkatan.getText().trim();

            if (nama.isEmpty() || nim.isEmpty() || angkatan.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Mahasiswa m = new Mahasiswa(0, nama, nim, angkatan);
            if (controller.addMahasiswa(m)) {
                JOptionPane.showMessageDialog(this, "Mahasiswa berhasil ditambahkan!");
                loadData(controller.getAllMahasiswa());
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan mahasiswa.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ─── Edit ────────────────────────────────────────────────────────────────
    private void handleEdit() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data mahasiswa yang ingin diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id           = (int) tableModel.getValueAt(selectedRow, 0);
        String namaCurrent     = (String) tableModel.getValueAt(selectedRow, 1);
        String nimCurrent      = (String) tableModel.getValueAt(selectedRow, 2);
        String angkatanCurrent = (String) tableModel.getValueAt(selectedRow, 3);

        JTextField fNama     = new JTextField(namaCurrent);
        JTextField fNim      = new JTextField(nimCurrent);
        JTextField fAngkatan = new JTextField(angkatanCurrent);

        Object[] fields = {
            "Nama:",     fNama,
            "NIM:",      fNim,
            "Angkatan:", fAngkatan
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Edit Mahasiswa", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            String nama     = fNama.getText().trim();
            String nim      = fNim.getText().trim();
            String angkatan = fAngkatan.getText().trim();

            if (nama.isEmpty() || nim.isEmpty() || angkatan.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Mahasiswa m = new Mahasiswa(id, nama, nim, angkatan);
            if (controller.updateMahasiswa(m)) {
                JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil diupdate!");
                loadData(controller.getAllMahasiswa());
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ─── Hapus ───────────────────────────────────────────────────────────────
    private void handleHapus() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data mahasiswa yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id   = (int) tableModel.getValueAt(selectedRow, 0);
        String nama = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus: " + nama + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteMahasiswa(id)) {
                JOptionPane.showMessageDialog(this, "Mahasiswa berhasil dihapus!");
                loadData(controller.getAllMahasiswa());
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ─── Helper button ───────────────────────────────────────────────────────
    private JButton createBtn(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}