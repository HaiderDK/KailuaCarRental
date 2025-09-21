package data.access;

import db.Database;
import model.Car;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarDataAccess {

    // finds all car data in the database by id order
    public List<Car> findAll() {
        List<Car> list = new ArrayList<>();
        String sql = "SELECT * FROM car ORDER BY car_id";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Car(
                        rs.getInt("car_id"), rs.getString("brand"), rs.getString("model"), rs.getString("fuel_type"),
                        rs.getString("registration_number"), rs.getInt("first_registration_year"), rs.getShort("first_registration_month"),
                        rs.getInt("odometer"), rs.getInt("car_category_id")));
            }
        } catch (SQLException e) {
            System.out.println("db.Database error: " + e.getMessage());
        }
        return list;
    }

}
