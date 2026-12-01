
package com.bookstore.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String savedUser = "";

        Cookie[] cookies = req.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("savedUser".equals(cookie.getName())) {
                    savedUser = cookie.getValue();
                    break;
                }
            }
        }

        resp.setContentType("text/html;charset=UTF-8");

        resp.getWriter().println("<html><body style='font-family:Arial;margin:40px'>");
        resp.getWriter().println("<h1>BookStore Login</h1>");
        resp.getWriter().println("<form action='login' method='post'>");

        resp.getWriter().println("<label>Username:</label><br>");
        resp.getWriter().println("<input type='text' name='username' value='"
                + savedUser + "' required><br><br>");

        resp.getWriter().println("<label>Password:</label><br>");
        resp.getWriter().println("<input type='password' name='password' required><br><br>");

        resp.getWriter().println("<input type='checkbox' name='remember' value='yes'> Remember my username<br><br>");

        resp.getWriter().println("<button type='submit'>Login</button>");
        resp.getWriter().println("</form></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("student".equals(user) && "java123".equals(pass)) {

            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            session.setAttribute("cart",
                    new java.util.LinkedHashMap<Integer, Integer>());

            if (req.getParameter("remember") != null) {
                Cookie cookie = new Cookie("savedUser", user);
                cookie.setMaxAge(7 * 24 * 60 * 60);
                cookie.setHttpOnly(true);
                resp.addCookie(cookie);
            }

            resp.sendRedirect(resp.encodeRedirectURL(
                    req.getContextPath() + "/catalog"));

        } else {
            resp.sendRedirect(req.getContextPath() + "/login.html");
        }
    }
}
