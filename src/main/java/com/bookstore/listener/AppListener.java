

package com.bookstore.listener;

import java.util.ArrayList;
import java.util.List;

import com.bookstore.model.Book;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        ServletContext context = event.getServletContext();

        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "Head First Java", "Kathy Sierra", 650));
        books.add(new Book(2, "Effective Java", "Joshua Bloch", 720));
        books.add(new Book(3, "Clean Code", "Robert Martin", 590));
        books.add(new Book(4, "The Pragmatic Programmer", "Andrew Hunt", 850));
        books.add(new Book(5, "Java Complete Reference", "Herbert Schildt", 780));

        context.setAttribute("catalogue", books);
        context.setAttribute("visitCount", 0);
        context.setAttribute("activeUsers", 0);

        System.out.println("BookStore started. Catalogue loaded!");
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        System.out.println("BookStore application stopped.");
    }

    @Override
    public void sessionCreated(HttpSessionEvent event) {
        ServletContext context = event.getSession().getServletContext();

        synchronized (context) {
            int count = (int) context.getAttribute("activeUsers");
            context.setAttribute("activeUsers", count + 1);
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        ServletContext context = event.getSession().getServletContext();

        synchronized (context) {
            int count = (int) context.getAttribute("activeUsers");
            context.setAttribute("activeUsers", Math.max(0, count - 1));
        }
    }
}
