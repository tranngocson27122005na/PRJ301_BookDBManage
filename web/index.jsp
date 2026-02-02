<%-- Document : index Created on : Feb 2, 2026, 10:29:00 AM Author : Admin --%>

    <%@page contentType="text/html" pageEncoding="UTF-8" %>
        <%@page import="dal.ProductDAO" %>
            <%@page import="model.Product" %>
                <%@page import="java.util.List" %>
                    <!DOCTYPE html>
                    <html>

                    <head>
                        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
                        <title>Product Management Dashboard</title>
                        <style>
                            * {
                                margin: 0;
                                padding: 0;
                                box-sizing: border-box;
                            }

                            body {
                                font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, sans-serif;
                                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                                min-height: 100vh;
                                padding: 40px 20px;
                            }

                            .container {
                                max-width: 1200px;
                                margin: 0 auto;
                            }

                            .header {
                                background: rgba(255, 255, 255, 0.95);
                                backdrop-filter: blur(10px);
                                padding: 30px 40px;
                                border-radius: 20px;
                                box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                                margin-bottom: 30px;
                                display: flex;
                                justify-content: space-between;
                                align-items: center;
                            }

                            h1 {
                                color: #2d3748;
                                font-size: 2.5em;
                                font-weight: 700;
                                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                                -webkit-background-clip: text;
                                -webkit-text-fill-color: transparent;
                                background-clip: text;
                            }

                            .btn-add {
                                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                                color: white;
                                padding: 14px 28px;
                                border: none;
                                border-radius: 12px;
                                font-size: 16px;
                                font-weight: 600;
                                cursor: pointer;
                                transition: all 0.3s ease;
                                box-shadow: 0 4px 15px rgba(102, 126, 234, 0.4);
                                text-decoration: none;
                                display: inline-block;
                            }

                            .btn-add:hover {
                                transform: translateY(-2px);
                                box-shadow: 0 6px 20px rgba(102, 126, 234, 0.6);
                            }

                            .table-container {
                                background: rgba(255, 255, 255, 0.95);
                                backdrop-filter: blur(10px);
                                border-radius: 20px;
                                box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                                overflow: hidden;
                            }

                            table {
                                width: 100%;
                                border-collapse: collapse;
                            }

                            thead {
                                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                            }

                            thead th {
                                color: white;
                                padding: 20px;
                                text-align: left;
                                font-weight: 600;
                                font-size: 14px;
                                text-transform: uppercase;
                                letter-spacing: 1px;
                            }

                            tbody tr {
                                border-bottom: 1px solid #e2e8f0;
                                transition: all 0.3s ease;
                            }

                            tbody tr:hover {
                                background: linear-gradient(90deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
                                transform: scale(1.01);
                            }

                            tbody td {
                                padding: 18px 20px;
                                color: #2d3748;
                                font-size: 15px;
                            }

                            .product-id {
                                font-weight: 600;
                                color: #667eea;
                            }

                            .product-name {
                                font-weight: 500;
                            }

                            .price {
                                color: #48bb78;
                                font-weight: 600;
                            }

                            .stock {
                                display: inline-block;
                                padding: 6px 12px;
                                background: #e6fffa;
                                color: #319795;
                                border-radius: 8px;
                                font-weight: 600;
                                font-size: 13px;
                            }

                            .actions {
                                display: flex;
                                gap: 10px;
                            }

                            .btn-action {
                                padding: 8px 16px;
                                border: none;
                                border-radius: 8px;
                                font-size: 13px;
                                font-weight: 600;
                                cursor: pointer;
                                transition: all 0.3s ease;
                                text-decoration: none;
                                display: inline-block;
                            }

                            .btn-edit {
                                background: #4299e1;
                                color: white;
                            }

                            .btn-edit:hover {
                                background: #3182ce;
                                transform: translateY(-1px);
                            }

                            .btn-delete {
                                background: #f56565;
                                color: white;
                            }

                            .btn-delete:hover {
                                background: #e53e3e;
                                transform: translateY(-1px);
                            }

                            .empty-state {
                                text-align: center;
                                padding: 60px 20px;
                                color: #718096;
                            }

                            .empty-state svg {
                                width: 100px;
                                height: 100px;
                                margin-bottom: 20px;
                                opacity: 0.5;
                            }

                            .empty-state h3 {
                                font-size: 1.5em;
                                margin-bottom: 10px;
                                color: #4a5568;
                            }

                            @media (max-width: 768px) {
                                .header {
                                    flex-direction: column;
                                    gap: 20px;
                                    text-align: center;
                                }

                                h1 {
                                    font-size: 2em;
                                }

                                table {
                                    font-size: 14px;
                                }

                                thead th,
                                tbody td {
                                    padding: 12px 10px;
                                }
                            }
                        </style>
                    </head>

                    <body>
                        <div class="container">
                            <div class="header">
                                <h1>🛍️ Product Management</h1>
                                <a href="crud?action=create" class="btn-add">+ Add New Product</a>
                            </div>

                            <div class="table-container">
                                <% ProductDAO dao=new ProductDAO(); List<Product> productList = dao.getAllProduct();

                                    if (productList != null && !productList.isEmpty()) {
                                    %>
                                    <table>
                                        <thead>
                                            <tr>
                                                <th>Product ID</th>
                                                <th>Product Name</th>
                                                <th>Category ID</th>
                                                <th>Units In Stock</th>
                                                <th>Unit Price</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <% for (Product product : productList) { %>
                                                <tr>
                                                    <td class="product-id">#<%= product.getProductId() %>
                                                    </td>
                                                    <td class="product-name">
                                                        <%= product.getProductName() %>
                                                    </td>
                                                    <td>
                                                        <%= product.getCategoryId() %>
                                                    </td>
                                                    <td><span class="stock">
                                                            <%= product.getUnitsInStock() %> units
                                                        </span></td>
                                                    <td class="price">$<%= product.getUnitPrice() %>
                                                    </td>
                                                    <td>
                                                        <div class="actions">
                                                            <a href="crud?action=update&id=<%= product.getProductId() %>"
                                                                class="btn-action btn-edit">Edit</a>
                                                            <a href="crud?action=delete&id=<%= product.getProductId() %>"
                                                                class="btn-action btn-delete"
                                                                onclick="return confirm('Are you sure you want to delete this product?')">Delete</a>
                                                        </div>
                                                    </td>
                                                </tr>
                                                <% } %>
                                        </tbody>
                                    </table>
                                    <% } else { %>
                                        <div class="empty-state">
                                            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"
                                                stroke="currentColor">
                                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                                    d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4" />
                                            </svg>
                                            <h3>No Products Found</h3>
                                            <p>Start by adding your first product to the database.</p>
                                        </div>
                                        <% } %>
                            </div>
                        </div>
                    </body>

                    </html>