package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("org.apache.derby.jdbc.ClientDriver");

            con = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/student_profiles",
                "APP",
                "APP"
            );

            System.out.println("Database Connected ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}