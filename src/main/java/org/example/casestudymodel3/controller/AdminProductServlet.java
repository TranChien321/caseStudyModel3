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

@WebServlet("/admin/products")
public class AdminProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            showProductList(req, resp);
        } else if (action.equals("edit")) {
            showEditForm(req, resp);
        } else {
            showProductList(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            resp.sendRedirect("products");
            return;
        }
        switch (action) {
            case "add":
                addProduct(req, resp);
                break;
            case "update":
                updateProduct(req, resp);
                break;
            case "delete":
                deleteProduct(req, resp);
                break;
            default:
                resp.sendRedirect("products");
        }
    }

    private void showProductList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try (Connection conn = new DBConnect().getConnect()) {
            ProductDAO dao = new ProductDAO(conn);
            List<Product> productList = dao.getAllActiveProducts();
            req.setAttribute("productList", productList);
            req.getRequestDispatcher("/admin/product-list.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("../view/error.jsp");
        }
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        try (Connection conn = new DBConnect().getConnect()) {
            ProductDAO dao = new ProductDAO(conn);
            int id = Integer.parseInt(idStr);
            Product p = dao.getProductById(id);
            req.setAttribute("product", p);
            req.getRequestDispatcher("/admin/product-form.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("../view/error.jsp");
        }
    }

    private void addProduct(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        try (Connection conn = new DBConnect().getConnect()) {
            ProductDAO dao = new ProductDAO(conn);
            Product p = new Product();
            p.setName(req.getParameter("name"));
            p.setPrice(Double.parseDouble(req.getParameter("price")));
            p.setImage(req.getParameter("image"));
            p.setDescription(req.getParameter("description"));
            p.setCategoryId(Integer.parseInt(req.getParameter("categoryId")));
            p.setActive(req.getParameter("isActive") != null);
            dao.addProduct(p);
            resp.sendRedirect("products");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("../view/error.jsp");
        }
    }

    private void updateProduct(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        try (Connection conn = new DBConnect().getConnect()) {
            ProductDAO dao = new ProductDAO(conn);
            Product p = new Product();
            p.setId(Integer.parseInt(req.getParameter("id")));
            p.setName(req.getParameter("name"));
            p.setPrice(Double.parseDouble(req.getParameter("price")));
            p.setImage(req.getParameter("image"));
            p.setDescription(req.getParameter("description"));
            p.setCategoryId(Integer.parseInt(req.getParameter("categoryId")));
            p.setActive(req.getParameter("isActive") != null);
            dao.updateProduct(p);
            resp.sendRedirect("products");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("../view/error.jsp");
        }
    }

    private void deleteProduct(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        try (Connection conn = new DBConnect().getConnect()) {
            ProductDAO dao = new ProductDAO(conn);
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteProduct(id);
            resp.sendRedirect("products");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("../view/error.jsp");
        }
    }
}