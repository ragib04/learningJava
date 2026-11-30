package Driver;

import java.sql.*;

public class MetaDataDriver
{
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

             DatabaseMetaData metaData = con.getMetaData(); // it will create
            System.out.println(metaData.getDatabaseProductName());
            System.out.println(metaData.getDatabaseProductVersion());
            System.out.println(metaData.getDriverName());
            System.out.println(metaData.getDriverVersion());
            System.out.println(metaData.getMaxColumnsInIndex());
            System.out.println(metaData.getMaxRowSize());
            System.out.println(metaData.getMaxColumnsInIndex());


            String sql = "Select * from Student";
            PreparedStatement pstm = con.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();

            System.out.println("from Here meta data result started");
             ResultSetMetaData resultSetMetaData= rs.getMetaData();
            System.out.println(resultSetMetaData.getColumnCount());
            System.out.println(resultSetMetaData.getColumnClassName(1));
            System.out.println(resultSetMetaData.getColumnName(1));
            System.out.println(resultSetMetaData.getColumnName(2));
            System.out.println(resultSetMetaData.getColumnName(3));
           // System.out.println(resultSetMetaData.getColumnName(4)); Exception : The column index is out of range: 4,
            // number of columns: 3.
            System.out.println(resultSetMetaData.getColumnType(2));
            System.out.println(resultSetMetaData.getColumnDisplaySize(3));
            System.out.println(resultSetMetaData.getColumnTypeName(2));
            System.out.println(resultSetMetaData.getTableName(1));
//            System.out.println(resultSetMetaData.getTableName(4));
//            while(rs.next()){
//                System.out.println(rs.getInt(1));
//                System.out.println(rs.getString(2));
//                System.out.println(rs.getInt(3));
//            }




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
