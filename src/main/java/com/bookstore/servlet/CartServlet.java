
package com.bookstore.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import com.bookstore.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            cart.put(id, cart.getOrDefault(id, 0) + 1);
            response.sendRedirect(response.encodeRedirectURL(
                    request.getContextPath() + "/cart"));
            return;
        }

        if ("remove".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            cart.remove(id);
        }

        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("catalogue");

        double total = 0;

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Shopping Cart</title></head>");
        out.println("<body style='font-family:Arial;margin:30px'>");
        request.getRequestDispatcher("/header").include(request, response);
        out.println("<h1>Your Shopping Cart</h1>");
        out.println("<p>Logged in as: " + session.getAttribute("user") + "</p>");

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>Book</th><th>Price</th><th>Quantity</th><th>Subtotal</th><th>Action</th></tr>");

        for (Book book : books) {
            int quantity = cart.getOrDefault(book.getId(), 0);

            if (quantity > 0) {
                double subtotal = book.getPrice() * quantity;
                total += subtotal;

                out.println("<tr>");
                out.println("<td>" + book.getTitle() + "</td>");
                out.println("<td>Rs. " + book.getPrice() + "</td>");
                out.println("<td>" + quantity + "</td>");
                out.println("<td>Rs. " + subtotal + "</td>");
                out.println("<td><a href='cart?action=remove&id="
                        + book.getId() + "'>Remove</a></td>");
                out.println("</tr>");
            }
        }

        out.println("</table>");
        out.println("<h3>Total: Rs. " + total + "</h3>");
        out.println("<p><a href='catalog'>Continue Shopping</a></p>");
        out.println("<p><a href='checkout'>Proceed to Checkout</a></p>");
        out.println("<p><a href='logout'>Logout</a></p>");

        out.println("</body></html>");
    }
}
