package com.obs.controller;
import com.obs.dao.UserDAO;
import com.obs.model.User;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        User user = new User(username, password);
        UserDAO dao = new UserDAO();
        try {
            boolean ok = dao.register(user);
            if (ok) response.sendRedirect("login.jsp");
            else { request.setAttribute("error","Registration failed"); request.getRequestDispatcher("register.jsp").forward(request,response); }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
