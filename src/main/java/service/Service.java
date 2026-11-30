package service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Service {
    private static Connection con;
    static {
        try{
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");
            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres",
                    "mdragibimran",
                    "123"
            );
            System.out.println("Connection established");

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
            throw new RuntimeException(e);
        } catch (SQLException e) {
            System.out.println("sql exception");
            throw new RuntimeException(e);
        }
    }
    public int save(Employe employe){
        int res = 0;
        String sql = "INSERT INTO employe VALUES(?, ?, ?, ?)";
        try{
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, employe.getId());
            pstm.setString(2, employe.getName());
            pstm.setInt(3, employe.getAge());
            pstm.setInt(4, employe.getSalary());

            res = pstm.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    public List<Employe> fetchAll(){
        // Implementation for fetching all employees from the database
        String sql = "Select * from employe";
        List<Employe> employes = new ArrayList<>();
        try{
            Statement stm = con.createStatement();
            java.sql.ResultSet rs = stm.executeQuery(sql);
            while(rs.next()){
                employes.add(new Employe(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(4),
                        rs.getInt(3)
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return employes;
    }
}
