<%-- Document : update Created on : Feb 2, 2026, 11:13:00 AM Author : Admin --%>

    <%@page contentType="text/html" pageEncoding="UTF-8" %>
        <%@page import="dal.ProductDAO" %>
            <%@page import="model.Product" %>
                <!DOCTYPE html>
                <html>

                <head>
                    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
                    <title>Update Product</title>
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
                            display: flex;
                            align-items: center;
                            justify-content: center;
                        }

                        .container {
                            max-width: 600px;
                            width: 100%;
                        }

                        .form-card {
                            background: rgba(255, 255, 255, 0.95);
                            backdrop-filter: blur(10px);
                            padding: 40px;
                            border-radius: 20px;
                            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                        }

                        h1 {
                            color: #2d3748;
                            font-size: 2em;
                            font-weight: 700;
                            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                            -webkit-background-clip: text;
                            -webkit-text-fill-color: transparent;
                            background-clip: text;
                            margin-bottom: 30px;
                            text-align: center;
                        }

                        .form-group {
                            margin-bottom: 25px;
                        }

                        label {
                            display: block;
                            color: #2d3748;
                            font-weight: 600;
                            margin-bottom: 8px;
                            font-size: 14px;
                            text-transform: uppercase;
                            letter-spacing: 0.5px;
                        }

                        input[type="text"],
                        input[type="number"] {
                            width: 100%;
                            padding: 14px 18px;
                            border: 2px solid #e2e8f0;
                            border-radius: 12px;
                            font-size: 15px;
                            transition: all 0.3s ease;
                            background: white;
                        }

                        input[type="text"]:focus,
                        input[type="number"]:focus {
                            outline: none;
                            border-color: #667eea;
                            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
                        }

                        input[readonly] {
                            background: #f7fafc;
                            cursor: not-allowed;
                        }

                        .button-group {
                            display: flex;
                            gap: 15px;
                            margin-top: 35px;
                        }

                        .btn {
                            flex: 1;
                            padding: 14px 28px;
                            border: none;
                            border-radius: 12px;
                            font-size: 16px;
                            font-weight: 600;
                            cursor: pointer;
                            transition: all 0.3s ease;
                            text-decoration: none;
                            display: inline-block;
                            text-align: center;
                        }

                        .btn-primary {
                            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                            color: white;
                            box-shadow: 0 4px 15px rgba(102, 126, 234, 0.4);
                        }

                        .btn-primary:hover {
                            transform: translateY(-2px);
                            box-shadow: 0 6px 20px rgba(102, 126, 234, 0.6);
                        }

                        .btn-secondary {
                            background: #e2e8f0;
                            color: #2d3748;
                        }

                        .btn-secondary:hover {
                            background: #cbd5e0;
                            transform: translateY(-2px);
                        }

                        .required {
                            color: #f56565;
                        }

                        .error-message {
                            background: #fed7d7;
                            color: #c53030;
                            padding: 15px;
                            border-radius: 12px;
                            margin-bottom: 20px;
                            text-align: center;
                        }

                        @media (max-width: 768px) {
                            .form-card {
                                padding: 30px 20px;
                            }

                            h1 {
                                font-size: 1.5em;
                            }

                            .button-group {
                                flex-direction: column;
                            }
                        }
                    </style>
                </head>

                <body>
                    <div class="container">
                        <div class="form-card">
                            <h1>✏️ Update Product</h1>

                            <% String error=(String) request.getAttribute("error"); if (error !=null) { %>
                                <div class="error-message">
                                    <%= error %>
                                </div>
                                <% } %>

                                    <% Product product=(Product) request.getAttribute("product"); if (product !=null) {
                                        %>
                                        <form action="crud?action=update" method="post" accept-charset="UTF-8">
                                            <input type="hidden" name="productId" value="<%= product.getProductId() %>">

                                            <div class="form-group">
                                                <label for="productId">Product ID</label>
                                                <input type="text" id="productIdDisplay"
                                                    value="<%= product.getProductId() %>" readonly>
                                            </div>

                                            <div class="form-group">
                                                <label for="productName">Product Name <span
                                                        class="required">*</span></label>
                                                <input type="text" id="productName" name="productName"
                                                    value="<%= product.getProductName() %>" required>
                                            </div>

                                            <div class="form-group">
                                                <label for="categoryId">Category ID <span
                                                        class="required">*</span></label>
                                                <input type="text" id="categoryId" name="categoryId"
                                                    value="<%= product.getCategoryId() %>" required>
                                            </div>

                                            <div class="form-group">
                                                <label for="unitsInStock">Units In Stock <span
                                                        class="required">*</span></label>
                                                <input type="number" id="unitsInStock" name="unitsInStock"
                                                    value="<%= product.getUnitsInStock() %>" required min="0">
                                            </div>

                                            <div class="form-group">
                                                <label for="unitPrice">Unit Price <span
                                                        class="required">*</span></label>
                                                <input type="number" id="unitPrice" name="unitPrice"
                                                    value="<%= product.getUnitPrice() %>" required min="0" step="0.01">
                                            </div>

                                            <div class="button-group">
                                                <button type="submit" class="btn btn-primary">Update Product</button>
                                                <a href="crud?action=list" class="btn btn-secondary">Cancel</a>
                                            </div>
                                        </form>
                                        <% } else { %>
                                            <div class="error-message">
                                                Product not found or invalid product ID.
                                            </div>
                                            <div class="button-group">
                                                <a href="crud?action=list" class="btn btn-secondary">Back to List</a>
                                            </div>
                                            <% } %>
                        </div>
                    </div>
                </body>


                <script>
                    // Smooth animations
                    document.addEventListener('DOMContentLoaded', function () {
                        const formCard = document.querySelector('.form-card');
                        formCard.style.opacity = '0';
                        formCard.style.transform = 'translateY(30px)';

                        setTimeout(() => {
                            formCard.style.transition = 'all 0.6s cubic-bezier(0.4, 0, 0.2, 1)';
                            formCard.style.opacity = '1';
                            formCard.style.transform = 'translateY(0)';
                        }, 100);

                        // Input animations
                        const inputs = document.querySelectorAll('input[type="text"], input[type="number"]');
                        inputs.forEach(input => {
                            input.addEventListener('focus', function () {
                                this.style.transform = 'scale(1.02)';
                                this.style.transition = 'transform 0.2s ease';
                            });

                            input.addEventListener('blur', function () {
                                this.style.transform = 'scale(1)';
                            });
                        });

                        // Button ripple
                        const buttons = document.querySelectorAll('.btn');
                        buttons.forEach(button => {
                            button.addEventListener('click', function (e) {
                                const ripple = document.createElement('span');
                                const rect = this.getBoundingClientRect();
                                const size = Math.max(rect.width, rect.height);
                                const x = e.clientX - rect.left - size / 2;
                                const y = e.clientY - rect.top - size / 2;

                                ripple.style.cssText = `
                        position: absolute;
                        width: ${size}px;
                        height: ${size}px;
                        left: ${x}px;
                        top: ${y}px;
                        border-radius: 50%;
                        background: rgba(255, 255, 255, 0.5);
                        transform: scale(0);
                        animation: ripple 0.6s ease-out;
                        pointer-events: none;
                    `;

                                this.style.position = 'relative';
                                this.style.overflow = 'hidden';
                                this.appendChild(ripple);

                                setTimeout(() => ripple.remove(), 600);
                            });
                        });
                    });

                    const style = document.createElement('style');
                    style.textContent = `
            @keyframes ripple {
                to {
                    transform: scale(4);
                    opacity: 0;
                }
            }
        `;
                    document.head.appendChild(style);
                </script>
                </body>

                </html>