package com.obs.controller;
import com.obs.dao.UserDAO;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        UserDAO dao = new UserDAO();
        try {
            boolean valid = dao.login(username, password);
            if (valid) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                response.sendRedirect("viewProducts.jsp");
            } else {
                request.setAttribute("error","Invalid credentials");
                request.getRequestDispatcher("login.jsp").forward(request,response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
