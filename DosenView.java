package view;

import controller.DosenController;
import model.Dosen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DosenView extends JFrame {

    private String loggedInUser;
    private DosenController controller;

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;

    public DosenView(String username) {
        this.loggedInUser = username;
        this.controller   = new DosenController();
        initComponents();
        loadData(controller.getAllDosen());
    }

    private void initComponents() {
        setTitle("Daftar Dosen");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 500);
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
        String[] columns = {"ID", "Nama", "NIDN"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(22);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Sembunyikan kolom ID
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scrollPane = new JScrollPane(table);

        // ── Tombol CRUD ──
        JPanel btnPanel = new JPanel(new GridLayout(4, 1, 0, 6));
        JButton btnTambah  = createBtn("Tambah Dosen", new Color(60, 160, 100));
        JButton btnEdit    = createBtn("Edit Dosen",   new Color(255, 165, 0));
        JButton btnHapus   = createBtn("Hapus Dosen",  new Color(200, 60, 60));
        JButton btnKembali = createBtn("Kembali",      new Color(100, 100, 100));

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

    private void loadData(List<Dosen> list) {
        tableModel.setRowCount(0);
        for (Dosen d : list) {
            tableModel.addRow(new Object[]{d.getId(), d.getNama(), d.getNidn()});
        }
    }

    private void handleSearch() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadData(controller.getAllDosen());
        } else {
            loadData(controller.searchDosen(keyword));
        }
    }

    private void handleTambah() {
        JTextField fNama = new JTextField();
        JTextField fNidn = new JTextField();

        Object[] fields = {"Nama:", fNama, "NIDN:", fNidn};
        int result = JOptionPane.showConfirmDialog(this, fields, "Tambah Dosen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String nama = fNama.getText().trim();
            String nidn = fNidn.getText().trim();

            if (nama.isEmpty() || nidn.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Dosen d = new Dosen(0, nama, nidn);
            if (controller.addDosen(d)) {
                JOptionPane.showMessageDialog(this, "Dosen berhasil ditambahkan!");
                loadData(controller.getAllDosen());
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan dosen.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleEdit() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dosen yang ingin diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id           = (int) tableModel.getValueAt(selectedRow, 0);
        String namaCurrent = (String) tableModel.getValueAt(selectedRow, 1);
        String nidnCurrent = (String) tableModel.getValueAt(selectedRow, 2);

        JTextField fNama = new JTextField(namaCurrent);
        JTextField fNidn = new JTextField(nidnCurrent);

        Object[] fields = {"Nama:", fNama, "NIDN:", fNidn};
        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Dosen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String nama = fNama.getText().trim();
            String nidn = fNidn.getText().trim();

            if (nama.isEmpty() || nidn.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Dosen d = new Dosen(id, nama, nidn);
            if (controller.updateDosen(d)) {
                JOptionPane.showMessageDialog(this, "Data dosen berhasil diupdate!");
                loadData(controller.getAllDosen());
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleHapus() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dosen yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id     = (int) tableModel.getValueAt(selectedRow, 0);
        String nama = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
            this, "Yakin ingin menghapus: " + nama + "?",
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteDosen(id)) {
                JOptionPane.showMessageDialog(this, "Dosen berhasil dihapus!");
                loadData(controller.getAllDosen());
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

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
