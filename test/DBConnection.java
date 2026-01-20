import java.sql.*;
public class DBConnection {
    Connection con;
    public Connection getConnectivity(){
        try{
            final String DB_URL = "jdbc:mysql://localhost/Dse251";
            final String USER = "root";
            final String Pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(DB_URL,USER,Pass);
        }
        catch(Exception e){
            System.out.println(e);
        
        }
    return con;
    }
}
