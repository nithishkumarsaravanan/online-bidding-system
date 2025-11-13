package com.obs.controller;
import com.obs.dao.ProductDAO;
import com.obs.model.Product;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class AddProductServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        double basePrice = Double.parseDouble(request.getParameter("basePrice"));
        Product p = new Product();
        try {
            p = new Product(0, name, basePrice, basePrice, null);
            ProductDAO dao = new ProductDAO();
            dao.addProduct(p);
            response.sendRedirect("viewProducts.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
