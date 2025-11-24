package com.UserReg;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/userdb";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static boolean insertUser(String f, String m, String l,
                                     String email, int age, String sex,
                                     String city, String address) {

        String sql = "INSERT INTO users "
                + "(first_name, middle_name, last_name, email, age, sex, city, address) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, f);
            pst.setString(2, m);
            pst.setString(3, l);
            pst.setString(4, email);
            pst.setInt(5, age);
            pst.setString(6, sex);
            pst.setString(7, city);
            pst.setString(8, address);

            pst.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
