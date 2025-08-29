package StudentApp;

import java.io.PrintStream;
import java.sql.*;

public class StudentsDAO {
    public void insertStudent(Students var1) {
        String var2 = "INSERT INTO student (roll_no, name, course, email) VALUES (?, ?, ?, ?)";

        try {
            Connection var3 = DBConnections.getConnection();
            PreparedStatement var4 = var3.prepareStatement(var2);
            var4.setInt(1, var1.getRollno());
            var4.setString(2, var1.getName());
            var4.setString(3, var1.getCourse());
            var4.setString(4, var1.getEmail());
            var4.executeUpdate();
            System.out.println("************| STUDENT DATA INSERTED SUCCESSFULLY..************|");
        } catch (Exception var5) {
            var5.printStackTrace();
        }

    }

    public void showstudent(int var1) {
        String var2 = "Select * from Student where roll_no=?";

        try {
            Connection var3 = DBConnections.getConnection();
            PreparedStatement var4 = var3.prepareStatement(var2);
            var4.setInt(1, var1);
            ResultSet var5 = var4.executeQuery();
            if (var5.next()) {
                System.out.println("******************|| STUDENT DETAILS ||******************");
                System.out.println("ROLL NUMBER:        |NAME:        |COURSE:        |EMAIL:        ");
                PrintStream var10000 = System.out;
                int var10001 = var5.getInt("roll_no");
                var10000.println(var10001 + "        |" + var5.getString("name") + "        |" + var5.getString("course") + "        |" + var5.getString("email"));
            } else {
                System.out.println("Entered RolL_NUM. is not exit...THANKS YOU....");
            }
        } catch (SQLException var6) {
            var6.printStackTrace();
        }

    }

    public void showallstudent() {
        String var1 = "Select * from Student ";

        try {
            Connection var2 = DBConnections.getConnection();
            Statement var3 = var2.createStatement();
            ResultSet var4 = var3.executeQuery(var1);
            System.out.println("\n");
            System.out.println("\n******************|| ALL STUDENTS ||******************\n");
            System.out.println("ROLL NUMBER:        |NAME:        |COURSE:        |EMAIL:        ");

            while (var4.next()) {
                PrintStream var10000 = System.out;
                int var10001 = var4.getInt("roll_no");
                var10000.println(var10001 + "                  |" + var4.getString("name") + " |" + var4.getString("course") + "      |" + var4.getString("email"));
            }
        } catch (SQLException var5) {
            var5.printStackTrace();
        }

    }
}

