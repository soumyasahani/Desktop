package com.demo;

import java.io.IOException;
import java.util.ArrayList;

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

        response.setContentType("text/html;charset=UTF-8");
        var out = response.getWriter();

        out.println("<html><head><title>Checkout</title></head><body>");
        out.println("<h2>Checkout</h2>");

        if (session == null) {
            out.println("<p>Your cart is empty.</p>");
            out.println("<a href='login.html'>Login</a>");
            out.println("</body></html>");
            return;
        }

        ArrayList<String> cart = new ArrayList<>();
        Object cartAttribute = session.getAttribute("cart");
        if (cartAttribute instanceof java.util.List<?> items) {
            for (Object item : items) {
                if (item instanceof String book) {
                    cart.add(book);
                }
            }
        }

        if (cart == null || cart.isEmpty()) {
            out.println("<p>Your cart is empty.</p>");
            out.println("<a href='catalogue.html'>Continue Shopping</a>");
            out.println("<br><a href='logout'>Logout</a>");
            out.println("</body></html>");
            return;
        }

        int total = 0;

        out.println("<h3>Order Summary</h3>");
        out.println("<ul>");

        for (String item : cart) {
            out.println("<li>" + item + "</li>");

            int separator = item.lastIndexOf("₹");

            if (separator >= 0) {
                try {
                    int price = Integer.parseInt(
                            item.substring(separator + 1).trim());

                    total += price;
                } catch (NumberFormatException e) {
                    // Skip an invalid price.
                }
            }
        }

        out.println("</ul>");
        out.println("<h3>Total: ₹" + total + "</h3>");

        out.println("<form action='checkout' method='post'>");
        out.println("<input type='submit' value='Place Order'>");
        out.println("</form>");

        out.println("<br><a href='cart'>Back to Cart</a>");
        out.println("<br><a href='logout'>Logout</a>");

        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.removeAttribute("cart");
        }

        response.setContentType("text/html;charset=UTF-8");

        var out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Order placed successfully!</h2>");
        out.println("<a href='catalogue.html'>Shop Again</a>");
        out.println("<br><a href='logout'>Logout</a>");
        out.println("</body></html>");
    }
}