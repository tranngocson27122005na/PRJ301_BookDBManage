package dal;

import java.util.ArrayList;
import java.util.List;
import model.Product;
import java.sql.*;

 // Kế Thừa thằng cha DBContext để sử dụng thuộc tính c.
public class ProductDAO extends DBContext {
    // Dành để truy vấn tất cả các dữ liệu của PRODUCT
    // Create , Read, Update, Delete
    
    private final String SELECT_PRODUCT = "Select * From Products";
    
    // CREATE trong DataBase là INSERT_ ok Hiểu chưa.
    // SQL Identity thì nó sẽ tự động thêm ID giúp
    // nên chúng ta khi INSERT không cần truyền vào ID
    private final String INSERT_PRODUCT = "INSERT INTO [dbo].[Products]\n" +
                                    "           ([ProductName]\n" +
                                    "           ,[CategoryId]\n" +
                                    "           ,[UnitsInStock]\n" +
                                    "           ,[UnitPrice])\n" +
                                    "     VALUES\n" +
                                    "           ( ?\n" +
                                    "           ,?\n" +
                                    "           ,?\n" +
                                    "           ,? )";
    
    private final String UPDATE_PRODUCT = "UPDATE Products SET " + 
                                        "       [ProductName] = ?\n" +
                                        "      ,[CategoryId] = ?\n" +
                                        "      ,[UnitsInStock] = ?\n" +
                                        "      ,[UnitPrice] = ?\n" +
                                        " WHERE ProductId = ?";
    private final String DELETE_PRODUCT = "DELETE FROM [dbo].[Products]\n" +
                                        "      WHERE ProductId = ?";
    
    
    // Khi thực thi -> DataBase ko câpj nhật gì cả chỉ là Truy vấn dữ liệu thôi.
    // nên nó sẽ sử dụng câu lệnh là:
    // excuteQuery();
    public List<Product> getAllProduct(){
        
        List<Product> ListRes = new ArrayList<>();
        
        try {
            PreparedStatement stm = c.prepareStatement(SELECT_PRODUCT);
            ResultSet rs = stm.executeQuery();
            
            while (rs.next()) {
                
              ListRes.add(
                       new Product(
                        rs.getString(1), // có thể điền tên bảng cũng được
                        rs.getString(2),
                        rs.getString(3), // Nhưng nay t thấy tiện hơn nên t dùng số cột cho nhanh.
                        rs.getString(4),
                        rs.getString(5)
                ));
            }
            return ListRes;
        } catch (Exception e) {
        }
        return null;
    }
    
    
    // Tạo hàm CREATE.
    // Nếu như nó insert thành công -> Hàm sẽ trả về true.
    // Nếu                thất baij -> Hàm sẽ trả về false.  
    
    // Khi excute query -> Nó sẽ thêm mới -> DataBase sẽ có sự cập nhật.
    // excuteUpdate(); => Đây là cập nhật kết quả của DataBase.
    public boolean insertNewProduct(Product product) {
        try {
            // Check if connection is null
            if (c == null) {
                System.out.println("ERROR: Database connection is NULL!");
                System.out.println("Please check DBContext configuration.");
                return false;
            }
            
            System.out.println("DEBUG: Connection OK, preparing statement...");
            PreparedStatement stm = c.prepareStatement(INSERT_PRODUCT);
// Câu lệnh này giúp chúng ta thay đổi những chỗ dấu hỏi chấm ???
// Thành cái giá trị mình mong muốn ok chưa.         
            stm.setString(1, product.getProductName());
            stm.setString(2, product.getCategoryId());
            stm.setString(3, product.getUnitsInStock());
            stm.setString(4, product.getUnitPrice());
            
            System.out.println("DEBUG: Executing INSERT query...");
            int n = stm.executeUpdate(); //Thằng này sẽ trả về cho anh 1 con số ok.
            System.out.println("DEBUG: Rows affected: " + n);
            
            if(n != 0) { //nếu đúng thì Kết quả đã thêm vào thành công.
                return true;
            }
            
        } catch (Exception e) {
          // Test nếu thấy lỗi k hiển đúng kết quả trong DataBase thì:
          // Sử dụng câu lệnh sau để kiểm tra xem.
          System.out.println("EXCEPTION in insertNewProduct:");
          System.out.println("Error message: " + e.getMessage());
          e.printStackTrace();
        }
        return false;
    }
    
    
    //Copy Paste tương tự hàm INSERT_ ở trên cho thằng UPDATE.
    public boolean updateNewProduct(Product product) {
        try {
            // Check if connection is null
            if (c == null) {
                System.out.println("ERROR: Database connection is NULL!");
                return false;
            }
            
            PreparedStatement stm = c.prepareStatement(UPDATE_PRODUCT);
// Có 5 ? chấm         
            stm.setString(1, product.getProductName());
            stm.setString(2, product.getCategoryId());
            stm.setString(3, product.getUnitsInStock());
            stm.setString(4, product.getUnitPrice());
            stm.setString(5, product.getProductId());
            
            int n = stm.executeUpdate(); //Thằng này sẽ trả về cho anh 1 con số ok.
            if(n != 0) { //nếu đúng thì Kết quả đã thêm vào thành công.
                return true;
            }
            
        } catch (Exception e) {
            System.out.println("EXCEPTION in updateNewProduct:");
            System.out.println("Error message: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
        
    
     //Copy Paste tương tự hàm INSERT_ ở trên cho thằng UPDATE, DELETE..
    public boolean removeNewProduct(String productId) { //Chỗ này phải truyền vào cái mình muốn xóa ok.
        try {
            PreparedStatement stm = c.prepareStatement(DELETE_PRODUCT);
// Hàm DELETE có duy nhất 1 dấu hỏi chấm thì phải sửa   ?        
            stm.setString(1, productId);
                     
// Khi xóa xong sẽ cập nhật database cho chúng ta.
            int n = stm.executeUpdate(); //Thằng này sẽ trả về cho anh 1 con số ok.
            if(n != 0) { //nếu đúng thì Kết quả đã thêm vào thành công.
                return true;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    
// Cách test 2 Hàm insert và update trên trước trong Java.
    // SQL Identity thì nó sẽ tự động thêm ID giúp
    // nên chúng ta khi INSERT không cần truyền vào ID
    public static void main(String[] args) {
        
        ProductDAO dao = new ProductDAO();
        
        dao.insertNewProduct(
                   new Product("", "TnS Entertainmanet", "2", "22", "205")
        ); //Test Run File nếu Success thì đã insert thành công trong DataBase ok.
        //Test xong comment lại ok.
        
//        dao.updateNewProduct(new Product
//                ("9", "TranNgocSon", "2", "100", "25"));
    //Test xong thì lại commnet lại thằng cu này, test thằng cu khác ok.
    
//            dao.removeNewProduct( //Hàm remove test k cần new ok
//                     "2"); // ôke hiểu chưa nè, test hàm remove ok.
    
    }

    
}// end class ProductDAO
