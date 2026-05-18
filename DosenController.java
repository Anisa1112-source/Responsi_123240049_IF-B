package controller;

import database.DatabaseConnection;
import model.Dosen;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DosenController {

    private Connection conn;

    public DosenController() {
        this.conn = DatabaseConnection.getConnection();
    }

    // ─── READ ALL ────────────────────────────────────────────────────────────
    public List<Dosen> getAllDosen() {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen ORDER BY id";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Dosen(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nidn")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error getAllDosen: " + e.getMessage());
        }
        return list;
    }

    // ─── SEARCH ──────────────────────────────────────────────────────────────
    public List<Dosen> searchDosen(String keyword) {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen WHERE nama LIKE ? OR nidn LIKE ? ORDER BY id";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Dosen(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nidn")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error searchDosen: " + e.getMessage());
        }
        return list;
    }

    // ─── CREATE ──────────────────────────────────────────────────────────────
    public boolean addDosen(Dosen d) {
        String sql = "INSERT INTO dosen (nama, nidn) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getNama());
            ps.setString(2, d.getNidn());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error addDosen: " + e.getMessage());
            return false;
        }
    }

    // ─── UPDATE ──────────────────────────────────────────────────────────────
    public boolean updateDosen(Dosen d) {
        String sql = "UPDATE dosen SET nama=?, nidn=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getNama());
            ps.setString(2, d.getNidn());
            ps.setInt(3, d.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updateDosen: " + e.getMessage());
            return false;
        }
    }

    // ─── DELETE ──────────────────────────────────────────────────────────────
    public boolean deleteDosen(int id) {
        String sql = "DELETE FROM dosen WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleteDosen: " + e.getMessage());
            return false;
        }
    }
}