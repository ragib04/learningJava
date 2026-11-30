package Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Service {
    public static void main(String[] args) {

        try{
            //step 1: load Register Driver
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");

            //stp 2: establish connection (url, username, pw)
            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "mdragibimran",
                    "123"
            );
            System.out.println("Connection established");

            //step 3: Create Statement
            Statement stm = con.createStatement();
            System.out.println("Statement created");



            //step 4 : Execute query
            String sql = "INSERT INTO school VALUES (101, 'Grish', 20)";

            //step 5: process result but we see later

            //step 6: close connection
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
