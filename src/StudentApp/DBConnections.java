package StudentApp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnections {
    static String url = "jdbc:mysql://localhost:3306/Student_port";
    static String username = "root";
    static String password = "Nolonger@001";

    public DBConnections() {
    }

    public static Connection getConnection() {
        Connection var0 = null;

        try {
            var0 = DriverManager.getConnection(url, username, password);
        } catch (Exception var2) {
            var2.printStackTrace();
        }

        return var0;
    }
}
