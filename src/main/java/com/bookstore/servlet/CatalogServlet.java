
package com.bookstore.servlet;

import java.io.IOException;
import java.util.List;
import java.io.PrintWriter;
import com.bookstore.model.Book;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CatalogServlet extends HttpServlet {

    private String currency;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        currency = config.getInitParameter("currency");

        System.out.println("CatalogServlet initialized.");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("catalogue");

        int visits = (int) getServletContext().getAttribute("visitCount");

        getServletContext().setAttribute("visitCount", visits + 1);

        java.io.PrintWriter out = response.getWriter();

        out.println("<html><head><title>BookStore</title></head>");
        out.println("<body style='font-family:Arial;margin:30px'>");
        request.getRequestDispatcher("/header").include(request, response);

        out.println("<h1>Welcome to BookStore</h1>");
        out.println("<p>Welcome! Browse our available books.</p>");

        out.println("<p>Active Users: "
                + getServletContext().getAttribute("activeUsers") + "</p>");

        out.println("<p>Total Visits: " + (visits + 1) + "</p>");

        out.println("<h2>Available Books</h2>");

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th><th>Action</th></tr>");

        for (Book book : books) {
            out.println("<tr>");
            out.println("<td>" + book.getId() + "</td>");
            out.println("<td>" + book.getTitle() + "</td>");
            out.println("<td>" + book.getAuthor() + "</td>");
            out.println("<td>" + currency + book.getPrice() + "</td>");
            out.println("<td><a href='cart?action=add&id="
                    + book.getId() + "'>Add to Cart</a></td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<p><a href='cart'>View Cart</a></p>");
        out.println("<p><a href='logout'>Logout</a></p>");

        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        System.out.println("CatalogServlet destroyed.");
    }
}
