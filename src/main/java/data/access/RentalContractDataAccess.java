package data.access;

import db.Database;
import model.RentalContract;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RentalContractDataAccess {

    // finds all rental contract data in the database in id order
    public List<RentalContract> findAll() {
        List<RentalContract> list = new ArrayList<>();
        String sql = "SELECT * FROM rental_contract ORDER BY rental_id";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            System.out.println("db.Database error: " + e.getMessage());
        }
        return list;
    }


    // creating a new model.RentalContract method
    public Integer insert(RentalContract rc) {
        String sql = "INSERT INTO rental_contract (from_date_time,to_date_time,max_km_allowed,start_odometer_km,end_odometer_km,customer_id,car_id) VALUES (?,?,?,?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setTimestamp(1, Timestamp.valueOf(rc.getFromDateTime()));
            ps.setTimestamp(2, Timestamp.valueOf(rc.getToDateTime()));
            ps.setInt(3, rc.getMaxKmAllowed());
            ps.setInt(4, rc.getStartOdometerKm());
            if (rc.getEndOdometerKm() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, rc.getEndOdometerKm());
            ps.setInt(6, rc.getCustomerId());
            ps.setInt(7, rc.getCarId());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
        return null;
    }


    private RentalContract map(ResultSet rs) throws SQLException {
        return new RentalContract(
                rs.getInt("rental_id"),
                rs.getTimestamp("from_date_time").toLocalDateTime(),
                rs.getTimestamp("to_date_time").toLocalDateTime(),
                rs.getInt("max_km_allowed"),
                rs.getInt("start_odometer_km"),
                (Integer) rs.getObject("end_odometer_km"),
                rs.getInt("customer_id"),
                rs.getInt("car_id")
        );
    }


    // method that edits km and date and updates the data
    public boolean updateEndKmAndDates(int rentalId, Integer endKm, LocalDateTime from, LocalDateTime to, Integer maxKm) {
        String sql = "UPDATE rental_contract SET end_odometer_km=?, from_date_time=?, to_date_time=?, max_km_allowed=? WHERE rental_id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (endKm == null) ps.setNull(1, Types.INTEGER);
            else ps.setInt(1, endKm);
            ps.setTimestamp(2, Timestamp.valueOf(from));
            ps.setTimestamp(3, Timestamp.valueOf(to));
            ps.setInt(4, maxKm);
            ps.setInt(5, rentalId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
            return false;
        }
    }


    // method that deletes a rental contract
    public boolean delete(int id) {
        String sql = "DELETE FROM rental_contract WHERE rental_id = ?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
            return false;
        }
    }
}
