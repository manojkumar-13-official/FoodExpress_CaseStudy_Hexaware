package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionUtil {

    private static final String url = "jdbc:mysql://localhost:3306/foodexpress_casestudy_db";
    private static final String username = "root";
    private static final String password = "Mano@bhu13$sql";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }
}
