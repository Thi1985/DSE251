import java.sql.*;
public class ViewData {
    public static void main(String[] args) {
        DBConnection db=new DBConnection();
        try{
        Connection con=db.getConnectivity();
        PreparedStatement psmt=con.prepareStatement("update staff set salary=? where id=?");
        psmt.setInt(1, 95000);
        psmt.setInt(2, 100);
        psmt.executeUpdate();
        /*
        ResultSet rs=psmt.executeQuery();
        while(rs.next()){
            System.out.println(rs.getString(1));
        }*/
        }
        catch(Exception e){
            System.out.println(e);
        }
        
    }
}
