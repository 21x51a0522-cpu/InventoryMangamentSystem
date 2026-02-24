package com.inventory.contoller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.inventory.model.Product;
import com.inventory.service.ProductService;
import com.inventory.service.ProductServiceImpl;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {

    private ProductService service = new ProductServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if ("view".equals(action)) {

            List<Product> list = service.getAllProducts();

            out.println("<h2>All Products</h2>");
            out.println("<a href='index.html'>Home</a><br><br>");

            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>ID</th><th>Name</th><th>Category</th><th>Price</th><th>Edit</th><th>Delete</th></tr>");

            for (Product p : list) {
                out.println("<tr>");
                out.println("<td>" + p.getId() + "</td>");
                out.println("<td>" + p.getName() + "</td>");
                out.println("<td>" + p.getCategory() + "</td>");
                out.println("<td>" + p.getPrice() + "</td>");
                out.println("<td><a href='product?action=edit&id=" + p.getId() + "'>Edit</a></td>");
                out.println("<td><a onclick='return confirm(\"Are you sure?\")' href='product?action=delete&id=" + p.getId() + "'>Delete</a></td>");
                out.println("</tr>");
            }

            out.println("</table>");
        }

        else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            service.deleteProduct(id);
            response.sendRedirect("product?action=view");
        }

        else if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Product product = service.getProductById(id);

            if (product != null) {

                out.println("<h2>Update Product</h2>");
                out.println("<form action='product' method='post'>");
                out.println("<input type='hidden' name='action' value='update'>");

                out.println("ID: <input type='number' name='id' value='" + product.getId() + "' readonly><br><br>");
                out.println("Name: <input type='text' name='name' value='" + product.getName() + "'><br><br>");
                out.println("Category: <input type='text' name='category' value='" + product.getCategory() + "'><br><br>");
                out.println("Price: <input type='number' step='0.01' name='price' value='" + product.getPrice() + "'><br><br>");

                out.println("<input type='submit' value='Update'> ");
                out.println("<a href='index.html'>Cancel</a>");
                out.println("</form>");
            } else {
                out.println("<h3>Product Not Found!</h3>");
                out.println("<a href='edit.html'>Try Again</a>");
            }
        }

        else if ("viewById".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            Product product = service.getProductById(id);

            out.println("<h2>Product Details</h2>");
            out.println("<a href='index.html'>Home</a><br><br>");

            if (product != null) {
                out.println("ID: " + product.getId() + "<br><br>");
                out.println("Name: " + product.getName() + "<br><br>");
                out.println("Category: " + product.getCategory() + "<br><br>");
                out.println("Price: " + product.getPrice());
            } else {
                out.println("<h3>Product Not Found!</h3>");
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        Product product = new Product();
        product.setId(Integer.parseInt(request.getParameter("id")));
        product.setName(request.getParameter("name"));
        product.setCategory(request.getParameter("category"));
        product.setPrice(Double.parseDouble(request.getParameter("price")));

        if ("add".equals(action)) {
            service.addProduct(product);
        }

        else if ("update".equals(action)) {
            service.updateProduct(product);
        }

        response.sendRedirect("product?action=view");
    }
}