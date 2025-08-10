package org.example.casestudymodel3.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.casestudymodel3.DatabaseAccess.ProductDAO;
import org.example.casestudymodel3.model.Product;
import org.example.casestudymodel3.utils.DBConnect;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet("/index")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try (Connection conn = new DBConnect().getConnect()) {
            ProductDAO dao = new ProductDAO(conn);
            List<Product> productList = dao.getAllActiveProducts();
            req.setAttribute("productList", productList);
            req.getRequestDispatcher("index.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("error.jsp");
        }
    }
}