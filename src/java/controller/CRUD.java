
package controller;

import dal.ProductDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;
import java.util.List;

/**
 * CRUD Controller - Xử lý tất cả các thao tác Create, Read, Update, Delete
 * URL: /crud?action=create|update|delete|list
 */
public class CRUD extends HttpServlet {

    private final ProductDAO dao = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if (action == null || action.isEmpty()) {
            action = "list"; // Default action
        }

        try {
            switch (action) {
                case "list":
                    handleList(request, response);
                    break;
                case "create":
                    handleCreateForm(request, response);
                    break;
                case "update":
                    handleUpdateForm(request, response);
                    break;
                case "delete":
                    handleDelete(request, response);
                    break;
                default:
                    handleList(request, response);
            }
        } catch (Exception e) {
            System.out.println("ERROR in CRUD.doGet: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("crud?action=list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {
            switch (action) {
                case "create":
                    handleCreateSubmit(request, response);
                    break;
                case "update":
                    handleUpdateSubmit(request, response);
                    break;
                default:
                    response.sendRedirect("crud?action=list");
            }
        } catch (Exception e) {
            System.out.println("ERROR in CRUD.doPost: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("crud?action=list");
        }
    }

    // ==================== LIST ====================
    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    // ==================== CREATE ====================
    private void handleCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("create.jsp").forward(request, response);
    }

    private void handleCreateSubmit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== CREATE PRODUCT ===");

        // Get parameters
        String productName = request.getParameter("productName");
        String categoryId = request.getParameter("categoryId");
        String unitsInStock = request.getParameter("unitsInStock");
        String unitPrice = request.getParameter("unitPrice");

        System.out.println("Product Name: " + productName);
        System.out.println("Category ID: " + categoryId);
        System.out.println("Units In Stock: " + unitsInStock);
        System.out.println("Unit Price: " + unitPrice);

        // Validate
        if (productName == null || productName.trim().isEmpty()) {
            request.setAttribute("error", "Product name is required");
            request.getRequestDispatcher("create.jsp").forward(request, response);
            return;
        }

        // Create product
        Product newProduct = new Product("", productName, categoryId, unitsInStock, unitPrice);
        boolean success = dao.insertNewProduct(newProduct);

        System.out.println("Insert Success: " + success);
        System.out.println("======================");

        if (success) {
            response.sendRedirect("crud?action=list");
        } else {
            request.setAttribute("error", "Failed to create product. Please check database connection.");
            request.getRequestDispatcher("create.jsp").forward(request, response);
        }
    }

    // ==================== UPDATE ====================
    private void handleUpdateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productId = request.getParameter("id");

        if (productId == null || productId.isEmpty()) {
            response.sendRedirect("crud?action=list");
            return;
        }

        // Get product by ID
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
            response.sendRedirect("crud?action=list");
        }
    }

    private void handleUpdateSubmit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== UPDATE PRODUCT ===");

        // Get parameters
        String productId = request.getParameter("productId");
        String productName = request.getParameter("productName");
        String categoryId = request.getParameter("categoryId");
        String unitsInStock = request.getParameter("unitsInStock");
        String unitPrice = request.getParameter("unitPrice");

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category ID: " + categoryId);
        System.out.println("Units In Stock: " + unitsInStock);
        System.out.println("Unit Price: " + unitPrice);

        // Validate
        if (productId == null || productId.trim().isEmpty()) {
            response.sendRedirect("crud?action=list");
            return;
        }

        // Update product
        Product product = new Product(productId, productName, categoryId, unitsInStock, unitPrice);
        boolean success = dao.updateNewProduct(product);

        System.out.println("Update Success: " + success);
        System.out.println("======================");

        if (success) {
            response.sendRedirect("crud?action=list");
        } else {
            request.setAttribute("error", "Failed to update product. Please check database connection.");
            request.setAttribute("product", product);
            request.getRequestDispatcher("update.jsp").forward(request, response);
        }
    }

    // ==================== DELETE ====================
    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productId = request.getParameter("id");

        if (productId != null && !productId.isEmpty()) {
            System.out.println("=== DELETE PRODUCT ===");
            System.out.println("Product ID: " + productId);

            boolean success = dao.removeNewProduct(productId);

            System.out.println("Delete Success: " + success);
            System.out.println("======================");
        }

        response.sendRedirect("crud?action=list");
    }

    @Override
    public String getServletInfo() {
        return "CRUD Controller - Handles all Create, Read, Update, Delete operations";
    }
}
