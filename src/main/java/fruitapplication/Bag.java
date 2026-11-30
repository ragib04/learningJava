package fruitapplication;

import Driver.Driver;

import java.sql.*;
import java.util.Scanner;

public class Bag {
    private static String url = "jdbc:postgresql://localhost:5432/school";
    private static String user = "mdragibimran";
    private static String pw = "123";

    static Scanner sc = new Scanner(System.in);

    public static boolean addfruit(String name, String taste)
            throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");

        String sql = "INSERT INTO bag (name, taste) VALUES (?, ?)";
        try (Connection con = DriverManager.getConnection(url, user, pw);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, taste);
            return ps.executeUpdate() > 0;
        }
    }

    public static void addfruit() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,user,pw);
        System.out.println("Enter the fruit name ");
        String name = sc.next();
        System.out.println("add the taste");
        String taste = sc.next();

        String sql = "Insert Into bag (name, taste) values (?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, taste);

        int n = ps.executeUpdate();
        if(n>0) System.out.println("fruit added successfully");
        else System.out.println("fruit not added");
        ps.close();
        con.close();
    }
    public static void searchfruit() throws ClassNotFoundException, SQLException {

            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection(url, user, pw);
            System.out.println("Enter the fruit name to search: ");
            String name = sc.next();

            String sql = "SELECT * FROM bag WHERE name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Fruit found: " + rs.getString("name") + ", Taste: " + rs.getString("taste"));
            } else {
                System.out.println("Fruit not found.");
            }
            rs.close();
            ps.close();
            con.close();
    }
    public static void removefruit() throws ClassNotFoundException, SQLException {
Class.forName("org.postgresql.Driver");
Connection con = DriverManager.getConnection(url, user, pw);
        System.out.println("Enter the fruit name to remove: ");
        String name = sc.next();
        String sql = "Delete from bag where name = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        int n = ps.executeUpdate();
        if(n>0) System.out.println("fruit removed successfully");
        else System.out.println("fruit not found");
        ps.close();
        con.close();

    }
    public static void listoffruit() throws SQLException, ClassNotFoundException {
Class.forName("org.postgresql.Driver");
Connection con = DriverManager.getConnection(url, user, pw);
String sql = "Select * from bag";
Statement stm = con.createStatement();
ResultSet rs = stm.executeQuery(sql);
while(rs.next()){
    System.out.println("Fruit name: " + rs.getString("name") + ", Taste: " + rs.getString("taste"));

}

    }
}
