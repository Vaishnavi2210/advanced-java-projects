package com.itshaala.servlet;

import com.itshaala.controller.ProductController;
import com.itshaala.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private ProductController productController = new ProductController();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       resp.getWriter().println(productController.getAll());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Product product = new Product();
        product.setName(req.getParameter("name"));
        resp.setContentType("text/html");

        product.setPrice(Integer.parseInt(req.getParameter("price")));
        productController.add(product);
        productController.getAll().forEach(p ->
                {
                    try {
                        resp.getWriter().println(p.toString());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
        );
    }
}
