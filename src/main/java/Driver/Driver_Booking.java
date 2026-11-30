package Driver;

import java.sql.*;

public class Driver_Booking {
    public static void main(String[] args) {

        try{
            //step 1
            Class.forName("org.postgresql.Driver");
            //stp 2
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "mdragibimran",
                    "123"
            );
            System.out.println("Connection established");

            String sqld = "Delete from pasenger_info where id = ?";
            String sqld1 = "Delete from flight_info where id = ?";
            String sqld2 = "Delete from payment_info where id = ?";
            PreparedStatement pstd = con.prepareStatement(sqld);
            PreparedStatement pstd1 = con.prepareStatement(sqld1);
            PreparedStatement pstd2 = con.prepareStatement(sqld2);


            pstd.setInt(1,100);
            pstd.addBatch();
            pstd.executeBatch();

            pstd1.setInt(1,1000);
            pstd1.addBatch();
            pstd1.executeBatch();

            pstd2.setInt(1,1);
            pstd2.addBatch();
            pstd2.executeBatch();

            con.setAutoCommit(false);


            String sql1 = "Insert into pasenger_info values(?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql1);

            pst.setInt(1, 100);
            pst.setString(2, "Adams");
            pst.setInt(3, 54);
            pst.setInt(4, 4000);
            pst.addBatch();
          pst.executeBatch();

            String sql2 = "Insert into flight_info values(?, ?, ?)";
            PreparedStatement pst1 = con.prepareStatement(sql2);
            pst1.setInt(1, 1000);
            pst1.setString(2, "Indigo");
            pst1.setString(3, "BLR");
            pst1.addBatch();
            pst1.executeBatch();

            String sql3 = "Inser into payment_info values(?,?,?)";
            PreparedStatement pst3 = con.prepareStatement(sql3);
            pst3.setInt(1, 1);
            pst3.setString(2, "Adams");
            pst3.setInt(3, 4000);
            pst3.addBatch();
            pst3.executeBatch();

           Savepoint savepoint =con.setSavepoint();
            if(Payment.status() == true){
                con.commit();
                System.out.println("data saved");

            }
            else {
                con.rollback(savepoint);
                System.out.println("payment failed");
            }


            //step 5
            con.close();


        }
        catch (ClassNotFoundException e){
            System.out.println("Driver not found");
        } catch (SQLException e) {
            System.out.println("sql exception");
            throw new RuntimeException(e);
        }
    }
}
