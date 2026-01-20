import java.sql.*;
public class DBConnectivity {
    
    public static void main(String[] args) {
      try{
          //load the driver
          Class.forName("com.mysql.cj.jdbc.Driver");
          String url="jdbc:mysql://localhost/dse251";
          String username="root";
          String password="";
          Connection con=DriverManager.getConnection(url, username, password);
          PreparedStatement psmt=con.prepareStatement("insert into student(id,name,age) values(?,?,?)");
          psmt.setInt(1, 101);
          psmt.setString(2, "Amal");
          psmt.setInt(3, 18);
          psmt.executeUpdate();
      }    
     
      catch(Exception e){
          System.out.println(e);
      }
    }
}
