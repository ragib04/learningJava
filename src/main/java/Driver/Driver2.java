package Driver;

import java.sql.*;

public class Driver2 {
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

//            String sql = "Delete from student where id >= ? and name = ?";
//
//            PreparedStatement pst = con.prepareStatement(sql);
//            pst.setInt(1, 103);
//            pst.setString(2,"David");
//            int res = pst.executeUpdate();
//            //*******Inserting Data
//
////            String sql = "INSERT INTO student VALUES (?, ?, ?)";
////
////            PreparedStatement pst = con.prepareStatement(sql);
////
////            pst.setInt(1, 102);
////            pst.setString(2, "Imran");
////            pst.setInt(3, 22);
//
//            String sql2 = "INSERT INTO student VALUES (?, ?, ?)";
//            PreparedStatement pst1 = con.prepareStatement(sql2);
//            pst1.setInt(1, 103);
//            pst1.setString(2, "David");
//            pst1.setInt(3, 23);
//            int res1 = pst1.executeUpdate();
//
//            PreparedStatement pst3 = con.prepareStatement(sql2);
//            pst3.setInt(1, 105);
//            pst3.setString(2, "Aleen");
//            pst3.setInt(3, 23);
//            int res3 = pst3.executeUpdate();
//
//
//            if (res != 0 || res1 !=0 || res3 != 0) {
//                System.out.println("Some changed is happened");
//            } else {
//                System.out.println("Data is not saved");
//            }

            String sqlu = "Update student set age = ? where id = ?";
            PreparedStatement pst = con.prepareStatement(sqlu);
            pst.setInt(1, 25);
            pst.setInt(2, 103);
int res = pst.executeUpdate();
            if (res != 0) {
                System.out.println("Some changed is happened with DB");
            } else {
                System.out.println("Data is not saved");
            }

            Statement stm = con.createStatement();
            String sql = "Select * from Student";
            ResultSet rs = stm.executeQuery(sql);

            while(rs.next()){
                System.out.println(rs.getInt(1));
                System.out.println(rs.getString(2));
                System.out.println(rs.getInt(3));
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
