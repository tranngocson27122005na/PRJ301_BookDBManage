
package controller;

import dal.ProductDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;

public class CreateController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to create.jsp
        request.getRequestDispatcher("create.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set encoding for Vietnamese characters
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // Get form parameters
            String productName = request.getParameter("productName");
            String categoryId = request.getParameter("categoryId");
            String unitsInStock = request.getParameter("unitsInStock");
            String unitPrice = request.getParameter("unitPrice");
            
            // Debug: Print received parameters
            System.out.println("=== CREATE PRODUCT DEBUG ===");
            System.out.println("Product Name: " + productName);
            System.out.println("Category ID: " + categoryId);
            System.out.println("Units In Stock: " + unitsInStock);
            System.out.println("Unit Price: " + unitPrice);
            
            // Validate parameters
            if (productName == null || productName.trim().isEmpty()) {
                System.out.println("ERROR: Product name is empty!");
                request.setAttribute("error", "Product name is required");
                request.getRequestDispatcher("create.jsp").forward(request, response);
                return;
            }
            
            // Create new product
            Product newProduct = new Product("", productName, categoryId, unitsInStock, unitPrice);
            
            // Insert to database
            ProductDAO dao = new ProductDAO();
            boolean success = dao.insertNewProduct(newProduct);
            
            System.out.println("Insert Success: " + success);
            System.out.println("===========================");
            
            if (success) {
                response.sendRedirect("list");
            } else {
                System.out.println("ERROR: Failed to insert product to database!");
                request.setAttribute("error", "Failed to create product. Please check database connection.");
                request.getRequestDispatcher("create.jsp").forward(request, response);
            }
        } catch (Exception e) {
            System.out.println("EXCEPTION in CreateController: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "An error occurred: " + e.getMessage());
            request.getRequestDispatcher("create.jsp").forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Create Product Controller";
    }
}
