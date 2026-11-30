package Driver;

import java.sql.*;

public class Driver1 {
    public static void main(String[] args) {

        try{
            //step 1
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");

            //stp 2
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "mdragibimran",
                    "123"
            );
            System.out.println("Connection established");

            //step 3
            Statement stm = con.createStatement();
            System.out.println("Statement created");

            String sql = "Select * from Student";
            ResultSet rs = stm.executeQuery(sql);

            while(rs.next()){
                System.out.println(rs.getInt(1));
                System.out.println(rs.getString(2));
                System.out.println(rs.getInt(3));
            }

//            String sql2 = "Delete from student where id = 101";
//            String sql3 = "Delete from student where id = 101";
//            String sql1 = "Insert Into Student values(101, 'Ragib', 23)";
            //step 4
//            stm.execute(sql1);
//            stm.execute(sql2);
//            stm.execute(sql3);
//usages of executeUpdate()
//            int res1 = stm.executeUpdate(sql2);
//            System.out.println(res1);
//            if(res1 != 0) System.out.println("data updated");
//            else System.out.println("data not updated");
////usages of executeUpdate()
//            int res = stm.executeUpdate(sql3);
//            System.out.println(res);
//            if(res != 0) System.out.println("data updated");
//            else System.out.println("data not updated");
//
//
//            int res2 = stm.executeUpdate(sql1);
//            System.out.println(res2);
//            if(res2 != 0) System.out.println("data updated");
//            else System.out.println("data not updated");
//            System.out.println("query executed");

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
