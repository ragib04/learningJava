package Driver;

import java.sql.*;

public class BatchExecutionDriver3 {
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

            String sql = "Insert into student values(?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, 108);
            pst.setString(2, "Adams");
            pst.setInt(3, 54);
            pst.addBatch();

            pst.setInt(1, 109);
            pst.setString(2, "Rocky");
            pst.setInt(3, 25);
            pst.addBatch();

            pst.setInt(1, 110);
            pst.setString(2, "Alice");
            pst.setInt(3, 29);
            pst.addBatch();

//            int res3[] = pst.executeBatch();
//
//            System.out.println("this is for insert");
//            for(int it: res3){
//                System.out.println(it);
//            }
            String sqlu = "Update student set age = ? where id = ?";
            PreparedStatement pst1 = con.prepareStatement(sqlu);
            pst1.setInt(1, 26);
            pst1.setInt(2, 103);
            pst1.addBatch();
            pst1.setInt(1, 30);
            pst1.setInt(2, 10002);
            pst1.addBatch();

            int res[] = pst1.executeBatch();
            System.out.println("this is for update");
            for(int it: res){
                System.out.println(it);
            }

            Statement stm = con.createStatement();
            String sqls = "Select * from Student";
            ResultSet rs = stm.executeQuery(sqls);

            while(rs.next()){
                System.out.println(rs.getInt(1));
                System.out.println(rs.getString(2));
                System.out.println(rs.getInt(3));
            }

            String sqld = "Delete from student where id = ?";
            PreparedStatement pstd = con.prepareStatement(sqld);
            pstd.setInt(1,100012);

            pstd.addBatch();

            pstd.setInt(1,  100001);
            pstd.addBatch();

            int resd[] = pstd.executeBatch();
            System.out.println("this is for delete");
            for(int i: resd){
                System.out.println(i);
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
