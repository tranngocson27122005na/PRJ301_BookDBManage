package controller;

import dal.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Product;

public class MainController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        // Get action parameter, default to "list"
        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            action = "list";
        }
        
        dal.ProductDAO dao = new dal.ProductDAO();
        
        switch (action) {
            case "create":
                handleCreate(request, response, dao);
                break;
            case "update":
                handleUpdate(request, response, dao);
                break;
            case "delete":
                handleDelete(request, response, dao);
                break;
            case "list":
            default:
                response.sendRedirect("index.jsp");
                break;
        }
    }
    
    private void handleCreate(HttpServletRequest request, HttpServletResponse response, dal.ProductDAO dao)
    throws ServletException, IOException {
        String productName = request.getParameter("productName");
        String categoryId = request.getParameter("categoryId");
        String unitsInStock = request.getParameter("unitsInStock");
        String unitPrice = request.getParameter("unitPrice");
        
        model.Product newProduct = new model.Product("", productName, categoryId, unitsInStock, unitPrice);
        boolean success = dao.insertNewProduct(newProduct);
        
        if (success) {
            response.sendRedirect("index.jsp");
        } else {
            response.sendRedirect("create.jsp?error=true");
        }
    }
    
    private void handleUpdate(HttpServletRequest request, HttpServletResponse response, dal.ProductDAO dao)
    throws ServletException, IOException {
        String productId = request.getParameter("productId");
        String productName = request.getParameter("productName");
        String categoryId = request.getParameter("categoryId");
        String unitsInStock = request.getParameter("unitsInStock");
        String unitPrice = request.getParameter("unitPrice");
        
        model.Product product = new model.Product(productId, productName, categoryId, unitsInStock, unitPrice);
        boolean success = dao.updateNewProduct(product);
        
        if (success) {
            response.sendRedirect("index.jsp");
        } else {
            response.sendRedirect("update.jsp?id=" + productId + "&error=true");
        }
    }
    
    private void handleDelete(HttpServletRequest request, HttpServletResponse response, dal.ProductDAO dao)
    throws ServletException, IOException {
        String productId = request.getParameter("id");
        
        if (productId != null && !productId.isEmpty()) {
            dao.removeNewProduct(productId);
        }
        
        response.sendRedirect("index.jsp");
    } 

//Biến toàn cục để cho cả doGet hay doPost đều đươc dùng. okk
    ProductDAO dao = new ProductDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
        List<Product> listRes = dao.getAllProduct();
        
        //Gọi thư viện có sẵn để sử dụng session.
        HttpSession session = request.getSession();
        session.setAttribute("LIST_PRODUCT", listRes);
        
        //Thay vì dùng .forward(request, response);
        // Trước kia :
        // Khi chưa dùng session
        // Thì cta đang gửi listRes thong qua request
        // getRequestDitparcher().forward(request, response);
        
        // Nhưng ngày nay sesion ra đời
        //Khi cta dùng session = như cloud như là cái đám mây
        // Dữ liệu listRes được đẩy lên đám mây = GG Driver ... Git, GitHub...
        // nên anh không cần FORWARD request nữa okkk. hiểu chưa k cần chuyển tiếp hơi mất công.
        // Ý nghĩa của câu này là thế nhé .
        response.sendRedirect("index.jsp");
        
    } 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {    
        
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
