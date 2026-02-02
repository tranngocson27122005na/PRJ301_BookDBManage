
package controller;

import dal.ProductDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;
import java.util.List;

public class UpdateController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get product ID from parameter
        String productId = request.getParameter("id");
        
        if (productId != null && !productId.isEmpty()) {
            ProductDAO dao = new ProductDAO();
            List<Product> list = dao.getAllProduct();
            
            Product product = null;
            if (list != null) {
                for (Product p : list) {
                    if (p.getProductId().equals(productId)) {
                        product = p;
                        break;
                    }
                }
            }
            
            if (product != null) {
                request.setAttribute("product", product);
                request.getRequestDispatcher("update.jsp").forward(request, response);
            } else {
                response.sendRedirect("list");
            }
        } else {
            response.sendRedirect("list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set encoding for Vietnamese characters
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // Get form parameters
            String productId = request.getParameter("productId");
            String productName = request.getParameter("productName");
            String categoryId = request.getParameter("categoryId");
            String unitsInStock = request.getParameter("unitsInStock");
            String unitPrice = request.getParameter("unitPrice");
            
            // Debug logging
            System.out.println("=== UPDATE PRODUCT DEBUG ===");
            System.out.println("Product ID: " + productId);
            System.out.println("Product Name: " + productName);
            System.out.println("Category ID: " + categoryId);
            System.out.println("Units In Stock: " + unitsInStock);
            System.out.println("Unit Price: " + unitPrice);
            
            // Validate
            if (productId == null || productId.trim().isEmpty()) {
                System.out.println("ERROR: Product ID is empty!");
                response.sendRedirect("list");
                return;
            }
            
            // Create product object with updated data
            Product product = new Product(productId, productName, categoryId, unitsInStock, unitPrice);
            
            // Update in database
            ProductDAO dao = new ProductDAO();
            boolean success = dao.updateNewProduct(product);
            
            System.out.println("Update Success: " + success);
            System.out.println("===========================");
            
            if (success) {
                response.sendRedirect("list");
            } else {
                System.out.println("ERROR: Failed to update product in database!");
                request.setAttribute("error", "Failed to update product. Please check database connection.");
                request.setAttribute("product", product);
                request.getRequestDispatcher("update.jsp").forward(request, response);
            }
        } catch (Exception e) {
            System.out.println("EXCEPTION in UpdateController: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "An error occurred: " + e.getMessage());
            response.sendRedirect("list");
        }
    }

    @Override
    public String getServletInfo() {
        return "Update Product Controller";
    }
}
