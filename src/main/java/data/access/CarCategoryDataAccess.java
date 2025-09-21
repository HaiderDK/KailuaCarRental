package data.access;

import db.Database;
import model.CarCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarCategoryDataAccess {

    // finds all car categories data in the database in id order
    public List<CarCategory> findAll() {
        List<CarCategory> list = new ArrayList<>();
        String sql = "SELECT * FROM car_category ORDER BY car_category_id";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new CarCategory(rs.getInt("car_category_id"), rs.getString("car_type"), rs.getString("description")));
            }
        } catch (SQLException e) {
            System.out.println("db.Database error: " + e.getMessage());
        }
        return list;
    }
}
