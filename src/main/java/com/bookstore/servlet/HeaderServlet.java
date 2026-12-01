
package com.bookstore.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/header")
public class HeaderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        String username = "Guest";

        if (session != null && session.getAttribute("user") != null) {
            username = (String) session.getAttribute("user");
        }

        String storeName = getServletContext().getInitParameter("storeName");

        if (storeName == null) {
            storeName = "BookStore";
        }

        PrintWriter out = response.getWriter();

        out.println("<div style='background:#eeeeee;padding:15px;margin-bottom:20px;'>");
        out.println("<h2>" + storeName + "</h2>");
        out.println("<p>Welcome, " + username + "!</p>");

        out.println("<a href='" + response.encodeURL(request.getContextPath() + "/catalog") + "'>Catalogue</a> | ");

        out.println("<a href='" + response.encodeURL(request.getContextPath() + "/cart") + "'>Shopping Cart</a> | ");

        out.println("<a href='" + response.encodeURL(request.getContextPath() + "/checkout") + "'>Checkout</a> | ");

        out.println("<a href='" + response.encodeURL(request.getContextPath() + "/logout") + "'>Logout</a>");

        out.println("</div>");
    }
}
