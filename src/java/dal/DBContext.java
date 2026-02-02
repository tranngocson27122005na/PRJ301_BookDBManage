package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {
// Cho các thằng cháu kế thừa nó chính là c;
    protected Connection c;

// Contructor() => Đây là cái phễu. dùng DataBase nào thì sửa tên lại DataBase đó ok!
    public DBContext() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=MyBookDB;encrypt=true;trustServerCertificate=true";
            String username = "sa";
            String pass = "123";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            c = DriverManager.getConnection(url,username,pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Hàm ngắt kết nối DataBase Close();
    public void closeConnection() {
        try {
            if (c != null && !c.isClosed()) {
                c.close();
                System.out.println("Connection closed successfully.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }
    
    // Test DataBase
    public static void main(String[] args) {
        DBContext db = new DBContext();   
    }
    
}//end class