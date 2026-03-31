package dao;

import Utils.DBConnection;
import entity.PC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PCDAO {
    public boolean insert(PC pc) {
        String sql = "INSERT INTO pcs(pc_name, area, config, price_per_hour, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pc.getName());
            ps.setString(2, pc.getArea());
            ps.setString(3, pc.getConfig());
            ps.setDouble(4, pc.getPricePerHour());
            ps.setString(5, pc.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<PC> findAll() {
        List<PC> list = new ArrayList<>();
        String sql = "SELECT * FROM pcs";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                PC pc = new PC();
                pc.setId(rs.getInt("id"));
                pc.setName(rs.getString("pc_name"));
                pc.setArea(rs.getString("area"));
                pc.setConfig(rs.getString("config"));
                pc.setPricePerHour(rs.getDouble("price_per_hour"));
                pc.setStatus(rs.getString("status"));

                list.add(pc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean update(PC pc) {
        String sql = "UPDATE pcs SET pc_name=?, area=?, config=?, price_per_hour=?, status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pc.getName());
            ps.setString(2, pc.getArea());
            ps.setString(3, pc.getConfig());
            ps.setDouble(4, pc.getPricePerHour());
            ps.setString(5, pc.getStatus());
            ps.setInt(6, pc.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM pcs WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public PC findById(int id) {
        String sql = "SELECT * FROM pcs WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                PC pc = new PC();
                pc.setId(rs.getInt("id"));
                pc.setName(rs.getString("pc_name"));
                pc.setArea(rs.getString("area"));
                pc.setConfig(rs.getString("config"));
                pc.setPricePerHour(rs.getDouble("price_per_hour"));
                pc.setStatus(rs.getString("status"));
                return pc;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<PC> findAvailableByArea(String area) {
        List<PC> list = new ArrayList<>();

        String sql = "SELECT * FROM pcs WHERE status = 'AVAILABLE' AND area = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, area);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PC pc = new PC();
                pc.setId(rs.getInt("id"));
                pc.setName(rs.getString("pc_name"));
                pc.setArea(rs.getString("area"));
                pc.setConfig(rs.getString("config"));
                pc.setStatus(rs.getString("status"));

                list.add(pc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}