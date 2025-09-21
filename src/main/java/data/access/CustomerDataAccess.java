package data.access;

import db.Database;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDataAccess {


    // finds all customers in the sql database
    public List<Customer> findAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer ORDER BY customer_id";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            System.out.println("db.Database error: " + e.getMessage());
        }
        return list;
    }

    // finds customer by id
    public Customer findById(int id) {
        String sql = "SELECT * FROM customer WHERE customer_id = ?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) {
            System.out.println("db.Database error: " + e.getMessage());
        }
        return null;
    }


    // creating a new customer method
    public Integer insert(Customer cu) {
        String sql = "INSERT INTO customer (first_name,last_name,address,zip,city,mobile_phone,phone,email,driver_licence_number,driver_since_date) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cu.getFirstName());
            ps.setString(2, cu.getLastName());
            ps.setString(3, cu.getAddress());
            ps.setInt(4, cu.getZip());
            ps.setString(5, cu.getCity());
            ps.setString(6, cu.getMobilePhone());
            if (cu.getPhone() == null) ps.setNull(7, Types.VARCHAR);
            else ps.setString(7, cu.getPhone());
            if (cu.getEmail() == null) ps.setNull(8, Types.VARCHAR);
            else ps.setString(8, cu.getEmail());
            ps.setString(9, cu.getDriverLicenceNumber());
            ps.setDate(10, Date.valueOf(cu.getDriverSinceDate()));
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
        return null;
    }


    // method to edit a customer and updating the data
    public boolean update(Customer cu) {
        String sql = "UPDATE customer SET first_name=?, last_name=?, address=?, zip=?, city=?, mobile_phone=?, phone=?, email=?, driver_licence_number=?, driver_since_date=? WHERE customer_id=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cu.getFirstName());
            ps.setString(2, cu.getLastName());
            ps.setString(3, cu.getAddress());
            ps.setInt(4, cu.getZip());
            ps.setString(5, cu.getCity());
            ps.setString(6, cu.getMobilePhone());
            if (cu.getPhone() == null) ps.setNull(7, Types.VARCHAR);
            else ps.setString(7, cu.getPhone());
            if (cu.getEmail() == null) ps.setNull(8, Types.VARCHAR);
            else ps.setString(8, cu.getEmail());
            ps.setString(9, cu.getDriverLicenceNumber());
            ps.setDate(10, Date.valueOf(cu.getDriverSinceDate()));
            ps.setInt(11, cu.getCustomerId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
            return false;
        }
    }


    // method to delete a customer
    public boolean delete(int id) {
        String sql = "DELETE FROM customer WHERE customer_id = ?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Delete failed (maybe FK in rental_contract?): " + e.getMessage());
            return false;
        }
    }



    private Customer map(ResultSet rs) throws SQLException {
        return new Customer(
                rs.getInt("customer_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("address"),
                rs.getInt("zip"),
                rs.getString("city"),
                rs.getString("mobile_phone"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("driver_licence_number"),
                rs.getDate("driver_since_date").toLocalDate()
        );
    }
}
