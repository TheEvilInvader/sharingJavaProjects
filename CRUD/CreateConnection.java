package CRUD;

import java.sql.Connection;
import java.sql.DriverManager;

public class CreateConnection {
	private static final String URL = "LINKYOURDATABSAE";
    private static final String USER = "USER";
    private static final String PASSWORD = "PASSWORD";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
