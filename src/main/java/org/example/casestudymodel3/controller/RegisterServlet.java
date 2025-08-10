package org.example.casestudymodel3.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.casestudymodel3.DatabaseAccess.UserDAO;
import org.example.casestudymodel3.model.User;
import org.example.casestudymodel3.utils.DBConnect;

import java.io.IOException;
import java.sql.Connection;

@WebServlet(name = "registerServlet", value = "/register-servlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        try {
            Connection conn = new DBConnect().getConnect();
            UserDAO userDAO = new UserDAO(conn);

            // Kiểm tra username đã tồn tại
            if (userDAO.checkUsernameExists(username)) {
                request.setAttribute("error", "Tên đăng nhập đã tồn tại!");
                request.getRequestDispatcher("view/register.jsp").forward(request, response);
                return;
            }

            // Mặc định vai trò là customer
            User newUser = new User(0, username, email, password, phone, address, "customer");
            userDAO.register(newUser);

            // Đăng ký thành công → chuyển về trang đăng nhập
            response.sendRedirect("index.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("view/error.jsp");
        }
    }
}
