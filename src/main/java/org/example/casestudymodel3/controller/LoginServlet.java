package org.example.casestudymodel3.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.casestudymodel3.DatabaseAccess.UserDAO;
import org.example.casestudymodel3.model.User;
import org.example.casestudymodel3.utils.DBConnect;

import java.io.IOException;
import java.sql.Connection;

@WebServlet(name = "LoginServlet", value = "/login-servlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");


        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("error", "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        try (Connection conn = new DBConnect().getConnect()) {
            UserDAO userDAO = new UserDAO(conn);
            User user = userDAO.login(username, password);

            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                if ("admin".equalsIgnoreCase(user.getRole())) {
                    response.sendRedirect("admin/products"); // Chuyển sang servlet quản lý sản phẩm
                } else if ("customer".equalsIgnoreCase(user.getRole())) {
                    response.sendRedirect("customer/products"); // Chuyển sang trang hiển thị sản phẩm cho customer
                } else {
                    request.setAttribute("error", "Tài khoản không hợp lệ!");
                    request.getRequestDispatcher("view/login.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu");
                request.getRequestDispatcher("view/login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("view/error.jsp");
        }
    }
}