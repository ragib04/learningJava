package jdbcdemo;

import Driver.Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {
    private static String url = "jdbc:postgresql://localhost:5432/school";
    private static String user = "mdragibimran";
    private static String pw = "123";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection(url, user, pw);

        System.out.println("Load Register completed");

        Statement stm = con.createStatement();

        System.out.println("connection stablished");


        String sql = "INSERT INTO student (sid, sname,gender,course,mobile) VALUES(5, 'Bob','Female','Testing',1436344)";

      int n = stm.executeUpdate(sql);
if(n>0) System.out.println("data inserted succefully");
else System.out.println("Not inserted");

stm.close();
con.close();


    }
}
