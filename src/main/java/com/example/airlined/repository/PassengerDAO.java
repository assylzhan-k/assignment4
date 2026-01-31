package com.example.airlined.repository;

import com.example.airlined.model.Passenger;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PassengerDAO {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/OOPassignment3AirlineS";
    private static final String USER = "postgres";
    private static final String PASSWORD = "assyl_07";

    public void addPassenger(Passenger p) throws SQLException {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "INSERT INTO passenger(name, passport_number) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setString(2, p.getPassportNumber());
        ps.executeUpdate();
        con.close();
    }

    public List<Passenger> getAllPassengers() throws SQLException {
        List<Passenger> list = new ArrayList<>();
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM passenger");
        while (rs.next()) {
            Passenger p = new Passenger();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setPassportNumber(rs.getString("passport_number"));
            list.add(p);
        }
        con.close();
        return list;
    }

    public void updatePassengerName(int id, String newName) throws SQLException {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "UPDATE passenger SET name = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newName);
        ps.setInt(2, id);
        ps.executeUpdate();
        con.close();
    }

    public void deletePassenger(int id) throws SQLException {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        String sql = "DELETE FROM passenger WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
