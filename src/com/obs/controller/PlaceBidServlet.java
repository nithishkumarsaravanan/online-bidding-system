package com.obs.controller;
import com.obs.dao.ProductDAO;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class PlaceBidServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        double bidAmount = Double.parseDouble(request.getParameter("bidAmount"));
        String bidderName = request.getParameter("bidderName");
        ProductDAO dao = new ProductDAO();
        try {
            dao.placeBid(productId, bidAmount, bidderName);
            response.sendRedirect("viewProducts.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
