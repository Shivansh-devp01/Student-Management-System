package StudentApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultsDAO {
    public void Insertresult(Results var1) {
        String var2 = "Insert into result(roll_no,maths,physics,chemistry ,total, percentage, status) values(?,?,?,?,?,?,?)";

        try {
            Connection var3 = DBConnections.getConnection();
            PreparedStatement var4 = var3.prepareStatement(var2);
            var4.setInt(1, var1.getRoll_no());
            var4.setFloat(2, var1.getMaths());
            var4.setFloat(3, var1.getPhysics());
            var4.setFloat(4, var1.getChemistry());
            float var5 = var1.getMaths() + var1.getPhysics() + var1.getChemistry();
            var4.setFloat(5, var5);
            float var6 = var5 / 300.0F * 100.0F;
            var4.setFloat(6, var6);
            String var7;
            if ((double) var6 > (double) 35.0F) {
                var7 = "PASS";
            } else {
                var7 = "FAIL";
            }

            var4.setString(7, var7);
            var4.executeUpdate();
            System.out.println("            \n SCORES ARE SUCCESSFULLY ENTERED........        \n");
        } catch (Exception var8) {
            var8.printStackTrace();
        }

    }

    public void Viewresult(int var1) {
        String var2 = "SELECT s.roll_no, s.name, s.course, r.maths, r.physics, r.chemistry, r.total, r.percentage, r.status FROM student s INNER JOIN result r ON s.roll_no = r.roll_no WHERE s.roll_no = ?";

        try {
            Connection var3 = DBConnections.getConnection();
            PreparedStatement var4 = var3.prepareStatement(var2);
            var4.setInt(1, var1);
            ResultSet var5 = var4.executeQuery();
            if (var5.next()) {
                System.out.println("****************|| STUDENT RESULT ||****************");
                System.out.println("Roll No : " + var5.getInt("roll_no"));
                System.out.println("Name    : " + var5.getString("name"));
                System.out.println("Course  : " + var5.getString("course"));
                System.out.println("-----------------------------------------");
                System.out.println("Maths     : " + var5.getInt("maths"));
                System.out.println("Physics   : " + var5.getInt("physics"));
                System.out.println("Chemistry : " + var5.getInt("chemistry"));
                System.out.println("-----------------------------------------");
                System.out.println("Total     : " + var5.getInt("total"));
                System.out.println("Percentage: " + var5.getDouble("percentage"));
                System.out.println("Status    : " + var5.getString("status"));
            } else {
                System.out.println("⚠ No result found for roll_no " + var1);
            }
        } catch (SQLException var6) {
            var6.printStackTrace();
        }

    }
}
