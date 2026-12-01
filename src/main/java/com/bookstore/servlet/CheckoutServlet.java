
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

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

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

        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("catalogue");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Checkout</title></head>");
        out.println("<body style='font-family:Arial;margin:30px'>");
        request.getRequestDispatcher("/header").include(request, response);
        out.println("<h1>Checkout Summary</h1>");
        out.println("<p>Customer: " + session.getAttribute("user") + "</p>");

        if (cart == null || cart.isEmpty()) {
            out.println("<h3>Your cart is empty!</h3>");
            out.println("<a href='catalog'>Continue Shopping</a>");
        } else {

            double total = 0;

            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>Book</th><th>Quantity</th><th>Price</th><th>Subtotal</th></tr>");

            for (Book book : books) {
                int quantity = cart.getOrDefault(book.getId(), 0);

                if (quantity > 0) {
                    double subtotal = book.getPrice() * quantity;
                    total += subtotal;

                    out.println("<tr>");
                    out.println("<td>" + book.getTitle() + "</td>");
                    out.println("<td>" + quantity + "</td>");
                    out.println("<td>Rs. " + book.getPrice() + "</td>");
                    out.println("<td>Rs. " + subtotal + "</td>");
                    out.println("</tr>");
                }
            }

            out.println("</table>");
            out.println("<h2>Grand Total: Rs. " + total + "</h2>");

            out.println("<form action='checkout' method='post'>");
            out.println("<button type='submit'>Confirm Order</button>");
            out.println("</form>");
        }

        out.println("<p><a href='cart'>Back to Cart</a></p>");
        out.println("<p><a href='logout'>Logout</a></p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart != null) {
            cart.clear();
        }

        response.sendRedirect(response.encodeRedirectURL(
                request.getContextPath() + "/checkout?success=true"));
    }
}
